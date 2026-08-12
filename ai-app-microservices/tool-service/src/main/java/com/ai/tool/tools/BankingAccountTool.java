package com.ai.tool.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BankingAccountTool {

    private final RestClient restClient;

    public BankingAccountTool(RestClient.Builder restClientBuilder) {

        this.restClient = restClientBuilder
                .baseUrl("http://localhost:8000") // Use the API Gateway base URL
                .build();
    }

    @Tool(description = """
            Get the current status of a bank account.
            Use this tool when the user asks whether an account is active,
            frozen, dormant, or closed. The account number is required.
            """)
    public AccountStatusResponse getAccountStatus(
            @ToolParam(description = "Bank account number, for example ACC1000001") String accountNumber
    ) {
        String url = "/api/accounts/{accountNumber}/getStatus=" + accountNumber;

        return restClient.get()
                .uri("/api/accounts/{accountNumber}/getStatus", accountNumber)
                .retrieve()
                .body(AccountStatusResponse.class);

    }

    public record AccountStatusResponse(
            String accountNumber,
            String status
    ) {
    }

}
