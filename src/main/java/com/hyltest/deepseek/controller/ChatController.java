package com.hyltest.deepseek.controller;

import com.hyltest.deepseek.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
@RequestMapping("/ai")
public class ChatController {

    @Autowired
    private ChatService chatService;


    @RequestMapping(value = "/chat", produces = "text/event-stream;charset=utf-8")  //produces = "text/html;charset=utf-8"：解决流式输出乱码问题
    public Flux<String> chat(String prompt,String conversationId) { //conversationId会话id，可由前端生成
        return chatService.createChatClient(prompt, conversationId);
    }
}
