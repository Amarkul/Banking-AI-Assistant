package com.banking.transaction.model;

import java.math.BigDecimal;

public record TransferRequest(
        String debitFromAccount,
        String creditToAccount,
        BigDecimal amount,
        String currency,
        String description,
        String idempotencyKey,
        String channel
) {
}
