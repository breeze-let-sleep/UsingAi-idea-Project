package com.hyltest.deepseek.pojo;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;

/**
 * 将message转换成ChatContent
 */
@NoArgsConstructor
@Data
public class ChatContent {
    private String role;
    private String content;

    public ChatContent(Message message) {
        MessageType messageType = message.getMessageType();
        switch (messageType) {
            case USER:
                this.role = "user";
                break;
            case ASSISTANT:
                this.role = "assistant";
                break;
            default:
                this.role = "unknown";
                break;
        }
        this.content = message.getText();
    }
}
