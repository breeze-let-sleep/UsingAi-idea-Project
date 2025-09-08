接入deepseek-chat聊天
快速入门对话聊天模型（纯prompt进行推理回答）：
1、创建spring boot工程，添加勾选openai依赖web，以及mysql的driver
2、在pom.xml中添加lombok依赖（方便使用）
3、在application.yaml文件中添加配置模型：
ai:
 openai:
  api-key: 你的apikey
  base-url: https://api.deepseek.com（可以从官方的参考文档中快速开始中找到）
  chat:
   options:
   model: deepseek-chat
   temperature: 0.7    //模型温度：模型生成的随机性，值越小输出结果越随机
4、创建congfig包并在包下建立一个全局配置类@Configuration
5、在配置类中添加配置：
@Bean
public ChatClient chatClient(**OpenAiChatModel** model){
    return ChatClient.builder(model)
        .defaultSystem("设置系统角色")
        .build();
}
6、在controller中添加接口，配置客户端：
@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;

    @RequestMapping("/chat")
    public String chat(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()     //如果是调用stream则是流式输出，即一个字一个字输出
                .content();
    }
}

spring ai使用aop原理来实现会话的拦截、增强等功能，即Advisor（官方已经封装好了）
