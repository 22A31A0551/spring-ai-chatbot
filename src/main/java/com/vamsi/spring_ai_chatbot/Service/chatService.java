package com.vamsi.spring_ai_chatbot.Service;

import com.vamsi.spring_ai_chatbot.dto.JavaTopic;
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
  //zero-shot Prompt

    public String zeroShotPrompt(String topic){
        return chatClient.prompt()
                .user("Explain "+topic+" in java and provide example")
                .call()
                .content();
    }
    public String  oneShortPrompt(String review){
        return chatClient.prompt()
                .user(user ->user.text("""
                    Classify customer reviews as Positive or Negative.

                    Example:
                    Review: "The product is excellent."
                    Sentiment: Positive

                    Now classify this review:
                    Review: "{review}"
                    Sentiment:
                    """)
                        .param("review", review))

                .call()
                .content();

    }
    //few shot prompt
    public String fewShotPrompt(String review) {

        return chatClient.prompt()
                .user(user -> user.text("""
                    Classify customer reviews as Positive or Negative.

                    Example 1:
                    Review: "The product is excellent."
                    Sentiment: Positive

                    Example 2:
                    Review: "The product is terrible."
                    Sentiment: Negative

                    Example 3:
                    Review: "I love this product."
                    Sentiment: Positive

                    Now classify this review:
                    Review: "{review}"
                    Sentiment:
                    """)
                        .param("review", review))
                .call()
                .content();
    }
    // Structucterd output conversion using entity()

    public JavaTopic structuredoutput(String topic){
        return chatClient.prompt()
                .system("you are an experienced java developer")
                .user(user -> user
                        .text("Explain {topic} in java."+
                              "  provide its name ,definition ,features")
                        .param("topic",topic))
                .call()
                .entity(JavaTopic.class);
    }


}
