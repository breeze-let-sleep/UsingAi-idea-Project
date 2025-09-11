package com.hyltest.deepseek.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;
//非流式输出，即等待结果返回再输出
/*    @RequestMapping("/chat")
    public String chat(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }*/

    //使用流式输出
    @RequestMapping(value = "/chat", produces = "text/html;charset=utf-8")  //produces = "text/html;charset=utf-8"：解决流式输出乱码问题
    public Flux<String> chat(String prompt,String conversationId) { //conversationId会话id，可由前端生成
        return chatClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))   //通过conversationId来唯一标识一次会话，实现会话隔离，即不同会话不会产生混乱
                .stream()   //使用流式输出
                .content();
    }
}
