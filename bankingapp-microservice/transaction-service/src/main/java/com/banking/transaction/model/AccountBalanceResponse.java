package com.banking.transaction.model;

import java.math.BigDecimal;

public record AccountBalanceResponse(
        String accountNumber,
        BigDecimal currentBalance,
        BigDecimal availableBalance,
        BigDecimal heldBalance
) {
}
