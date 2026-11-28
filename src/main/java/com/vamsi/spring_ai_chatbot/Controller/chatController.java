package com.vamsi.spring_ai_chatbot.Controller;

import com.vamsi.spring_ai_chatbot.Service.chatService;
import com.vamsi.spring_ai_chatbot.dto.ChatRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class chatController {
    private  final chatService chatService;

    public chatController(chatService chatService) {
        this.chatService = chatService;
    }
    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request){
        return chatService.askAi(request.message());
    }
      // reusable prompt - Prompt Template

    @PostMapping("/reusablePrompt")
    public String reusable(@RequestBody ChatRequest request){
        return chatService.reusableprompt(request.message());
    }
}
