package com.itheima.consultant.config;

/**
 * 文件名：AiServiceConfig
 * 作者：24141
 * 创建日期：2026/3/30
 * 描述：
 */


import com.itheima.consultant.aiservice.ConsultantService;
import com.itheima.consultant.tools.OrderTools;
import com.itheima.consultant.tools.ReservationTool;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.skills.Skills;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiServiceConfig {

    @Autowired
    private ReservationTool reservationTool;

    @Autowired
    private OrderTools orderTools;

    @Bean
    public ConsultantService consultantService(
            Skills skills,
            ChatModel openAiChatModel,
            StreamingChatModel openAiStreamingChatModel,
            ChatMemoryProvider chatMemoryProvider,
            ContentRetriever contentRetriever
    ) {
        return AiServices.builder(ConsultantService.class)
                         .chatModel(openAiChatModel)                       // 普通对话模型
                         .streamingChatModel(openAiStreamingChatModel)    // 流式对话模型
                         .chatMemoryProvider(chatMemoryProvider)          // 会话记忆
                         .contentRetriever(contentRetriever)              // 知识检索
                         .toolProvider(skills.toolProvider())             // Skills 注入
                         .tools(reservationTool)
                         .tools(orderTools)
                         .systemMessage("You have access to the following skills:\n"
                                 + skills.formatAvailableSkills()
                                 + "\nWhen the user's request relates to one of these skills, read its SKILL.md before proceeding.")
                         .build();
    }
}