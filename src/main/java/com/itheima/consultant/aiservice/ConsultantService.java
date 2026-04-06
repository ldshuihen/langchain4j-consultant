package com.itheima.consultant.aiservice;

import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

//@AiService(
//        wiringMode = AiServiceWiringMode.EXPLICIT,
//        chatModel = "openAiChatModel",
//        streamingChatModel = "openAiStreamingChatModel",
//        chatMemoryProvider = "chatMemoryProvider",
//        contentRetriever = "contentRetriever",
//        tools = {"reservationTool","OrderTools"}
//)
public interface ConsultantService {

    //@SystemMessage(fromResource = "system.txt")
    Flux<String> chat(@MemoryId String memoryId, @UserMessage String message);
}