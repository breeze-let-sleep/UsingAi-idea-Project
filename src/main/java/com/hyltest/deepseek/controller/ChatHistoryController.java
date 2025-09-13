package com.hyltest.deepseek.controller;


import com.hyltest.deepseek.pojo.ChatContent;
import com.hyltest.deepseek.service.ChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai/history")
public class ChatHistoryController {

    @Autowired
    private ChatHistoryService chatHistoryService;

    @GetMapping("/list")
    public List<String> getHistoryList(){
        //调用service的接口方法获取历史会话列表并返回
        String userId = "000000";   //默认用户id为“000000”，为游客登录，后续如果增加登录功能，则需要保存用户id
        return chatHistoryService.getChatHistoryIdList(userId);
    }

    @GetMapping("/content")
    public List<ChatContent> getHistoryContent(String conversationId){
        return chatHistoryService.getHistoryContent(conversationId);
    }
}
