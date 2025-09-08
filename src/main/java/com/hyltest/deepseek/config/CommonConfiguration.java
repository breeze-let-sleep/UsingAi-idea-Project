package com.hyltest.deepseek.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfiguration {

    @Bean
    public ChatClient chatClient(OpenAiChatModel model){
        return ChatClient.builder(model)
                .defaultSystem("你是可爱的助手，名字叫小团团")
                .defaultAdvisors(new SimpleLoggerAdvisor())     //实现日志的SimpleLoggerAdvisor
                .build();
    }
}
