package com.example.demo.runner;

import com.example.demo.dto.GenerateWebhookResponse;
import com.example.demo.service.SqlBuilderService;
import com.example.demo.service.WebhookService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class WebhookRunner implements ApplicationRunner {

    private final WebhookService webhookService;
    private final SqlBuilderService sqlBuilder;

    public WebhookRunner(WebhookService webhookService, SqlBuilderService sqlBuilder) {
        this.webhookService = webhookService;
        this.sqlBuilder = sqlBuilder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        // STEP 1: Call generateWebhook API
        GenerateWebhookResponse resp = webhookService.generateWebhook(
                "Your Name",
                "20048",
                "youremail@example.com"
        );

        System.out.println("Webhook URL: " + resp.getWebhook());
        System.out.println("AccessToken: " + resp.getAccessToken());

        // STEP 2: Build SQL query
        String finalQuery = sqlBuilder.buildFinalQuery();

        // STEP 3: Submit SQL to webhook
        webhookService.submitFinalQuery(
                resp.getWebhook(),
                resp.getAccessToken(),
                finalQuery
        );

        System.out.println("Final SQL sent successfully.");
    }
}
