package com.hyltest.deepseek.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfiguration {

    @Bean
    public ChatMemory chatMemory(){ //ChatMemory保存了会话记录（与ai的对话）的详情
        return MessageWindowChatMemory.builder().build();   //构建一个基于消息窗口的记忆体对象（记忆库），用于管理聊天对话历史。
    }

    @Bean
    public ChatClient chatClient(OpenAiChatModel model,ChatMemory chatMemory){
        return ChatClient.builder(model)    //以OpenAiChatModel为形参构建一个聊天模型
                .defaultSystem("你是可爱的助手，名字叫小团团")    //设置了一个固定的系统角色描述。这意味着在每次与用户交互时，AI 都会以“小团团”这个角色进行回复。
                .defaultAdvisors(
                        new SimpleLoggerAdvisor(),       //实现日志记录的SimpleLoggerAdvisor
                        //MessageChatMemoryAdvisor：通过指定 ChatMemory 实现管理会话记忆。每次交互时从记忆库ChatMemory检索历史消息，并将其作为消息集合注入提示词。
                        MessageChatMemoryAdvisor.builder(chatMemory).build()    //实现对话历史的记忆功能，确保上下文连贯
                )
                .build();   //构建一个ChatClient对象，并返回给Spring容器管理
    }
}
