package com.hyltest.deepseek.controller;


import com.hyltest.deepseek.service.ChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ai/history")
public class ChatHistoryController {

    @Autowired
    private ChatHistoryService chatHistoryService;

    @GetMapping("/list")
    public List<String> getHistoryList(){
        //调用service的接口方法获取历史会话列表并返回
        String userId = "000000";
        return chatHistoryService.getChatHistoryIdList(userId);
    }
}
