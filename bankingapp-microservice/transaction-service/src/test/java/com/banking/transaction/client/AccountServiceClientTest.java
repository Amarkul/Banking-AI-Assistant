package com.banking.transaction.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceClientTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private RetryTemplate retryTemplate;

    @InjectMocks
    private AccountServiceClient accountServiceClient;

    @Test
    void updateBalanceReturnsTrueWhenRemoteCallSucceeds() {
        when(retryTemplate.execute(any())).thenAnswer(invocation -> {
            org.springframework.retry.RetryCallback<Boolean, Exception> callback = invocation.getArgument(0);
            return callback.doWithRetry(null);
        });
        when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(Void.class)))
                .thenReturn(ResponseEntity.ok().build());

        boolean result = accountServiceClient.updateBalance("ACC001", 50.0);

        assertTrue(result);
        verify(restTemplate).exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(Void.class));
    }

    @Test
    void updateBalanceReturnsFalseWhenServiceIsUnavailable() {
        when(retryTemplate.execute(any())).thenThrow(new ResourceAccessException("timeout"));

        boolean result = accountServiceClient.updateBalance("ACC001", 50.0);

        assertFalse(result);
    }
}
