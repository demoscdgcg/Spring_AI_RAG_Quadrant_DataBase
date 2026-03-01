package com.akash.SpringAI.Controller;

import com.akash.SpringAI.adviser.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptTemplateController {

    private final ChatClient chatClient;

    public PromptTemplateController(ChatClient.Builder chatCliBuilder) {
        this.chatClient = chatCliBuilder.build();
    }

    //    getiing data from the UserPromptTemplte.st
    @Value("classpath:/promptTemplates/userPromptTemplate.st")
    Resource userPromptTemplate;

    @GetMapping("/email")
    public String chat(@RequestParam("customerName") String customerName,
                       @RequestParam("customerMessage") String customerMessage) {
        return chatClient
                .prompt()
//                .advisors(new TokenUsageAuditAdvisor())
                .advisors(new SimpleLoggerAdvisor())
                .user(promptTemplateSpec ->
                promptTemplateSpec.text(userPromptTemplate)
                        .param("customerName", customerName)
                        .param("customerMessage", customerMessage))
                .call()
                .content();
    }
}
