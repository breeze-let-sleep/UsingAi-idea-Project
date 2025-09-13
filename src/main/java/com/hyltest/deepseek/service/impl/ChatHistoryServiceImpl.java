package com.hyltest.deepseek.service.impl;

import com.hyltest.deepseek.mapper.ChatMapper;
import com.hyltest.deepseek.pojo.ChatContent;
import com.hyltest.deepseek.service.ChatHistoryService;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {

    @Autowired
    private ChatMapper chatMapper;
    @Autowired
    private ChatMemory chatMemory;

    @Override
    public List<String> getChatHistoryIdList(String userId) {
        return chatMapper.getHistoryListByUserId(userId);
    }

    @Override
    public List<ChatContent> getHistoryContent(String conversationId) {
        /*
        在CommonConfiguration中我们设置了一个chatMemory，里面存的就是会话记录，所以我们要从里面
        通过会话id去获得相应内容。进入后发现get方法是传入一个会话id，然后返回一个会话记录列表的，类型为Message，
        我们要的是[{role:xxx,content:xxx}]，里面是一个对象；点进去后发现MessageType是枚举类型，为role。此外，messageType继承
        content，进去发现getText是获取content
         */
        List<Message> messages = chatMemory.get(conversationId);
        if (messages.isEmpty()){
            return List.of();
        }
        return messages.stream().map(ChatContent::new).toList();
    }
}
