package com.itheima.consultant.config;

import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.ClassPathDocumentLoader;
import dev.langchain4j.data.document.parser.apache.pdfbox.ApachePdfBoxDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.HostAndPort;
import redis.clients.jedis.JedisClientConfig;
import redis.clients.jedis.UnifiedJedis;

import java.util.List;

@Configuration
public class CommonConfig {

    @Autowired
    private OpenAiChatModel model;

    @Autowired
    private EmbeddingModel embeddingModel;

    // ==================== 手动创建 Redis Embedding Store ====================
    // ==================== 新版 Jedis 正确写法 ====================
    private static final String REDIS_HOST = "192.168.137.128";
    private static final int REDIS_PORT = 6379;
    private static final String REDIS_PASSWORD = "123321";

    // 正确创建 UnifiedJedis（解决抽象类不能实例化的问题）
    @Bean
    public UnifiedJedis unifiedJedis() {
        HostAndPort hostAndPort = new HostAndPort(REDIS_HOST, REDIS_PORT);
        // 抽象类不能new，必须用 builder
        DefaultJedisClientConfig config = DefaultJedisClientConfig.builder()
                                                                  //.password(REDIS_PASSWORD)
                                                                  .build();
        return new UnifiedJedis(hostAndPort, config);
    }
    @Bean
    public EmbeddingStore<TextSegment> embeddingStore(UnifiedJedis unifiedJedis) {
        return RedisEmbeddingStore.builder()
                                  .unifiedJedis(unifiedJedis)
                                  .dimension(1024) // 向量维度
                                  .build();
    }

    // ==================== Content Retriever ====================
    @Bean
    public ContentRetriever contentRetriever(@Lazy EmbeddingStore<TextSegment> embeddingStore) {
        return EmbeddingStoreContentRetriever.builder()
                                             .embeddingStore(embeddingStore)
                                             .embeddingModel(embeddingModel)
                                             .minScore(0.5)
                                             .maxResults(3)
                                             .build();
    }

    // ==================== ChatMemoryProvider ====================
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory.builder()
                                                  .id(memoryId)
                                                  .maxMessages(20)
                                                  .build();
    }

    // ==================== 文档 ingest（启动完成后执行，避免循环） ====================
    @Bean
    public ApplicationRunner documentIngestRunner(EmbeddingStore<TextSegment> embeddingStore) {
        return args -> {
            List<Document> documents = ClassPathDocumentLoader.loadDocuments(
                    "content", new ApachePdfBoxDocumentParser()
            );

            DocumentSplitter splitter = DocumentSplitters.recursive(500, 100);

            EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                                                                    .embeddingStore(embeddingStore)
                                                                    .documentSplitter(splitter)
                                                                    .embeddingModel(embeddingModel)
                                                                    .build();

            System.out.println("========== 开始 ingest PDF 文档，共 " + documents.size() + " 个文件 ==========");
            ingestor.ingest(documents);
            System.out.println("========== 文档 ingest 完成！==========");
        };
    }
}