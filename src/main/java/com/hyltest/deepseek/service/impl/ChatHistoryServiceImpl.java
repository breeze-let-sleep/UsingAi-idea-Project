package com.hyltest.deepseek.service.impl;

import com.hyltest.deepseek.mapper.ChatMapper;
import com.hyltest.deepseek.service.ChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {

    @Autowired
    private ChatMapper chatMapper;

    @Override
    public List<String> getChatHistoryIdList(String userId) {
        return chatMapper.getHistoryListByUserId(userId);
    }
}
