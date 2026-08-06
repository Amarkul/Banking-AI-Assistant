package com.banking.transaction.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transactions")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Transaction {

    @Id
    private String id;
    private String transactionId;
    private String transferId;
    private String accountNumber;
    private String transactionType; // DEBIT, CREDIT
    private String status;
    private BigDecimal amount;
    private String currency = "INR";
    private String description;

    // Client request key: prevents accidental duplicate debit/credit requests.
    private String idempotencyKey;

    private String referenceNumber;
    private String channel; // WEB, MOBILE, ATM, BRANCH, SYSTEM

    // Useful later for transfers and payments.
    private String counterpartyAccountNumber;
    private String counterpartyName;

    private BigDecimal balanceAfterTransaction;
    private String failureReason;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @Version
    private Long version;
}
