package com.vamsi.spring_ai_chatbot.Controller;

import com.vamsi.spring_ai_chatbot.Service.chatService;
import com.vamsi.spring_ai_chatbot.dto.ChatRequest;
import com.vamsi.spring_ai_chatbot.dto.ChatRequestTwoParam;
import com.vamsi.spring_ai_chatbot.dto.JavaTopic;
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

    @PostMapping("/reusableprompts")
    public String reusablePrompts(@RequestBody ChatRequestTwoParam chatrequest){
        return chatService.reusablePrompts(chatrequest.topic(),chatrequest.language());
    }

    //Zero-Shot-Prompt
    @PostMapping("/zeroshot")
    public String zeroShotPrompt(@RequestBody ChatRequest chatRequest) {
        return chatService.zeroShotPrompt(chatRequest.message());
    }

    //one short prompt
    public String oneShortPrompt(@RequestBody  ChatRequest request){
        return chatService.oneShortPrompt(request.message());
    }
    //few short prompt
    @PostMapping("/fewshotpeompt")
    public String fewShortPrompt(@RequestBody ChatRequest request){
        return chatService.fewShotPrompt(request.message());
    }
    @PostMapping("/Structop")
    public JavaTopic structuredop(@RequestBody ChatRequest request){
        return chatService.structuredoutput(request.message());
    }
 }
