package com.vamsi.spring_ai_chatbot.dto;

import java.util.List;

public record JavaTopic(
        String name,
        String definition,
        List<String> features
) {
}
