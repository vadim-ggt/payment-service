package com.innowise.paymentService.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RandomNumberClient {

    private final RestClient restClient = RestClient.create();

    @Value("${random.api.url}")
    private String externalApiUrl;

    public Integer getRandomNumber() {
        try {
            String response = restClient.get()
                    .uri(externalApiUrl)
                    .header("User-Agent", "PaymentService/1.0")
                    .retrieve()
                    .body(String.class);

            if (response != null) {
                return Integer.parseInt(response.trim());
            }
        } catch (Exception e) {
            System.err.println("External API failed: " + e.getMessage());
        }
        return 1;
    }
}
