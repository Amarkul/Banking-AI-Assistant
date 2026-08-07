package com.banking.transaction.controller;

import com.banking.transaction.model.Transaction;
import com.banking.transaction.model.TransferRequest;
import com.banking.transaction.model.TransferResponse;
import com.banking.transaction.service.TransactionService;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(TransactionController.class);
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/debit")
    public ResponseEntity<Transaction> debit(@RequestBody Transaction transaction) {
        logger.info("Received debit request: {}", transaction);
        Transaction debit = transactionService.debit(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(debit);
    }

    @PostMapping("/credit")
    public ResponseEntity<Transaction> credit(@RequestBody Transaction transaction) {
        logger.info("Received credit request: {}", transaction);
        Transaction credit = transactionService.credit(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(credit);
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@PathVariable String accountNumber) {
        logger.info("Fetching transaction history for account number: {}", accountNumber);
        List<Transaction> transactions = transactionService.getTransactionHistory(accountNumber);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable String id) {
        logger.info("Fetching transaction by ID: {}", id);
        Optional<Transaction> transaction = transactionService.getTransactionById(id);
        return transaction.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        logger.info("Fetching all transactions");
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(@RequestBody TransferRequest transferRequest) {
        logger.info("Received transfer request: {}", transferRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transactionService.transferAmount(transferRequest));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Transaction Service is running");
    }

}
