package com.vamsi.spring_ai_chatbot.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class chatService {
    private final ChatClient chatClient;

    public chatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String askAi(String message){

        return chatClient.prompt()
                .system("You are a strict Java interviewer.\n" +
                        "Ask only one question at a time.\n" +
                        "Do not provide answers directly.")
                .user(message)
                .call()
                .content();



    }
           public String reusableprompt(String topic){

        return chatClient.prompt()
                .system("You are an experienced java developer")
                .user(user -> user
                        .text("Explain {topic} in java with an example.")
                        .param("topic",topic))
                .call()
                .content();
           }


           public String reusablePrompts(String topic,String language){

        return chatClient.prompt()
                .system("You ara a java developer")
                .user(user -> user
                        .text("Explain {topic} in {language} in java")
                        .param("topic",topic)
                        .param("language",language))
                .call()
                .content();
}



}
