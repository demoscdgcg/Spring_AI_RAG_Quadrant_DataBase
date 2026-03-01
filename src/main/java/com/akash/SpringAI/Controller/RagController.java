package com.akash.SpringAI.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    @Value("classpath:/promptTemplates/systemPromptRandomDataTemplate.st")
    //@Value("classpath:/PromptTemplates/systemPromptRandomDataTemplate.st")
    //C:\Users\Dell\Desktop\Spring_AI_POC\SpringAI\SpringAI\src\main\resources\PromptTemplates\systemPromptRandomDataTemplate.st
    Resource promptTemplate;
    private final ChatClient chatClient;

    private final VectorStore vectorStore;

    public RagController(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    @GetMapping("/random/chat")
    public ResponseEntity<String> randomChat(
//            @RequestHeader("username") String username,
                                             @RequestParam("message") String message) {
        SearchRequest searchRequest =
                SearchRequest.builder().query(message).topK(3).similarityThreshold(0.5).build();
        List<Document> similarDocs =  vectorStore.similaritySearch(searchRequest);
        String similarContext = similarDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

//        chatClient.prompt()
//                .system(promptSystemSpec -> promptSystemSpec.text(promptTemplate)
//                        .param("documents", similarContext))
//                .advisors(a -> a.param(CONVERSATION_ID, username))
//                .user(message)
//                .call().content();
        return ResponseEntity.ok(similarContext);
    }
}
