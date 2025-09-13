package com.hyltest.deepseek.service;

import reactor.core.publisher.Flux;

public interface ChatService {
    /**
     * 保存会话id并创建一个聊天助手
     * @param prompt 用户输入的提示词
     * @param conversationId 会话ID
     * @return 聊天结果（流式）
     */
    Flux<String> createChatClient(String prompt,String conversationId);
}
