package com.example.demo.service;

import com.example.demo.dto.GenerateWebhookRequest;
import com.example.demo.dto.GenerateWebhookResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;

@Service
public class WebhookService {

    private final WebClient webClient;

    public WebhookService(WebClient webClient) {
        this.webClient = webClient;
    }

    public GenerateWebhookResponse generateWebhook(String name, String regNo, String email) {

        GenerateWebhookRequest body = new GenerateWebhookRequest(name, regNo, email);

        return webClient.post()
                .uri("https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(GenerateWebhookResponse.class)
                .block();
    }

    public void submitFinalQuery(String webhookUrl, String accessToken, String finalQuery) {

        var body = java.util.Map.of("finalQuery", finalQuery);

        webClient.post()
                .uri(webhookUrl)
                .header("Authorization", accessToken)  // test expects raw token
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
