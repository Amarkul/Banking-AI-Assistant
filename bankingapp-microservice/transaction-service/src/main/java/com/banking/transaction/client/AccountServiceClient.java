package com.banking.transaction.client;

import com.banking.transaction.model.AccountBalanceResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

//import java.util.Map;

@Service
public class AccountServiceClient {

    private static final Logger log = LoggerFactory.getLogger(AccountServiceClient.class);

    private final RestTemplate restTemplate;
    private final RetryTemplate retryTemplate;

    @Autowired
    public AccountServiceClient(RestTemplate restTemplate, RetryTemplate retryTemplate) {
        this.restTemplate = restTemplate;
        this.retryTemplate = retryTemplate;
    }

    public AccountBalanceResponse updateBalance(String accountNumber, BigDecimal amount) {
        String url = "http://account-service/api/accounts/" + accountNumber + "/updateBalance?amount=" + amount;

        try {
            return retryTemplate.execute(context -> {
                ResponseEntity<AccountBalanceResponse> response = restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        HttpEntity.EMPTY,
                        AccountBalanceResponse.class
                );

                if (!response.getStatusCode().is2xxSuccessful()
                        || response.getBody() == null) {
                    return null;
                }

                return response.getBody();
            });
        } catch (HttpClientErrorException ex) {
            log.warn("Account service rejected the balance update request: {}", ex.getStatusCode());
            return null;
        } catch (ResourceAccessException ex) {
            log.warn("Account service was unreachable during balance update: {}", ex.getMessage());
            return null;
        } catch (Exception ex) {
            log.warn("Unexpected error while updating balance in account service", ex);
            return null;
        }
    }
}
