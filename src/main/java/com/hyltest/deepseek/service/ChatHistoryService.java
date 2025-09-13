package com.hyltest.deepseek.service;

import com.hyltest.deepseek.pojo.ChatContent;

import java.util.List;

public interface ChatHistoryService {

    /**
     * 获取历史会话id列表
     * @param userId 用户id，用于获取该用户所有的历史
     * @return 所有的历史会话id组成的列表
     */
    List<String> getChatHistoryIdList(String userId);

    /**
     * 获取历史会话内容
     *
     * @param conversationId 会话id
     * @return 会话内容组成的列表
     */
    List<ChatContent> getHistoryContent(String conversationId);
}
