package com.banking.transaction.model;

import java.time.Instant;

public record TransferResponse(
         TransferRequest transferRequest,
         Transaction debitTransaction,
         Transaction creditTransaction,
         Instant processedAt

) {
}
