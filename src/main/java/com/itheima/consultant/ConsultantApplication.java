package com.itheima.consultant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
        // 排除有问题的 Redis Embedding Store 自动配置
        dev.langchain4j.community.store.embedding.redis.spring.RedisEmbeddingStoreAutoConfiguration.class
})
public class ConsultantApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConsultantApplication.class, args);
    }
}