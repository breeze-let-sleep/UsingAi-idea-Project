package com.hyltest.deepseek.service.impl;

import com.hyltest.deepseek.mapper.ChatMapper;
import com.hyltest.deepseek.pojo.ChatDeepseek;
import com.hyltest.deepseek.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;


@RequiredArgsConstructor
@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;
    @Autowired
    private ChatMapper chatMapper;


    @Override
    public Flux<String> createChatClient(String prompt, String conversationId) {
        //1、先保存会话id
        //默认用户id为“000000”，为游客登录，后续如果增加登录功能，则需要保存用户id
        //如果会话id已经存在，则不需要重复保存
        String userId = "000000";
        List<ChatDeepseek> flag=chatMapper.isContainConversationId(userId, conversationId);
        if (flag.isEmpty()){
            ChatDeepseek chatDeepseek = new ChatDeepseek(userId,conversationId);
            chatMapper.saveConversationId(chatDeepseek);
        }


        //2、创建聊天助手
        //非流式输出，即等待结果返回再输出
        /*  @RequestMapping("/chat")
            public String chat(String prompt) {
                return chatClient.prompt()
                        .user(prompt)
                        .call()
                        .content();
            }*/
        //流式输出
        return chatClient.prompt()
                    .user(prompt)
                    .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))   //通过conversationId来唯一标识一次会话，实现会话隔离，即不同会话不会产生混乱
                    .stream()   //使用流式输出
                    .content();
    }
}
