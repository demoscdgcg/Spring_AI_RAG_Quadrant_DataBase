package com.akash.SpringAI.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class StreamController {

    private final ChatClient chatClient;

    public StreamController(ChatClient chatClient){
        this.chatClient=chatClient;
    }

    @GetMapping("/stream")
    public Flux<String> getStream(@RequestParam("message") String message){
        return chatClient.prompt().user(message).stream().content();
    }

    //what is flux
    //suppose thread are running and giveing rsponce to llm through Stream() . due flux it will start give responce untill it
    //thread excution not cmoplite.

}
