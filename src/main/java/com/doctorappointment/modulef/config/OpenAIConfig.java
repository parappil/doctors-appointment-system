package com.doctorappointment.modulef.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;

import com.openai.api.OpenAiClient;

@Configuration
public class OpenAIConfig {
    
    @Value("${openai.api.key}")
    private String openaiApiKey;
    
    @Value("${openai.api.model: gpt-3.5-turbo}")
    private String openaiModel;
    
    @Bean
    public OpenAiClient openAiClient() {
        return OpenAiClient.builder()
                .apiKey(openaiApiKey)
                .build();
    }
}