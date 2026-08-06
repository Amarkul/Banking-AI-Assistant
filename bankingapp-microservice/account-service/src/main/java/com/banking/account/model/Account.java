package com.banking.account.model;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "accounts")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Account {

    @Id
    private String id;
    private String accountNumber;
    private String customerId;

    private String currency = "INR";
    private String accountType; // SAVINGS, CURRENT, SALARY
    private String status = "ACTIVE"; // ACTIVE, FROZEN, DORMANT, CLOSED

    private BigDecimal currentBalance = BigDecimal.ZERO;
    private BigDecimal availableBalance = BigDecimal.ZERO;
    private BigDecimal heldBalance = BigDecimal.ZERO;
    private String branchCode;

    private Instant openedAt;
    private Instant createdAt;
    private Instant updatedAt;

    private Long version;

}
