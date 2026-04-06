package com.xi.consultant.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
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