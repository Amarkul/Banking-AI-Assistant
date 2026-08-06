package com.banking.transaction.client;

import com.banking.transaction.model.Transactions;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


@Component
public class AIClient {

    private final RestTemplate plainRestTemplate;
    private final String aiServiceUrl = "http://localhost:8084/api/ai/analyze-transaction";

    public AIClient(RestTemplate plainRestTemplate) {
        this.plainRestTemplate = plainRestTemplate;
    }

    public String getTransactionAnalysis(Transactions transaction) {
        ResponseEntity<String> response = plainRestTemplate.postForEntity(aiServiceUrl, transaction, String.class);
        return response.getBody();
    }
}
