package com.banking.transaction.service;

import com.banking.transaction.client.AccountServiceClient;
import com.banking.transaction.model.AccountBalanceResponse;
import com.banking.transaction.model.Transaction;
import com.banking.transaction.model.TransferRequest;
import com.banking.transaction.model.TransferResponse;
import com.banking.transaction.repository.TransactionRepository;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(TransactionService.class);
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountServiceClient accountServiceClient;


    public Transaction debit(Transaction transaction) {

        transaction.setTransactionId(generateTransactionId());
        transaction.setStatus("PENDING");
        transaction.setTransactionType("DEBIT");

        AccountBalanceResponse accountBalanceResponse = accountServiceClient.updateBalance(
                transaction.getAccountNumber(), transaction.getAmount().negate());
        logger.info("Account service response for debit: {}", accountBalanceResponse);

        if (accountBalanceResponse != null) {
            logger.info("Debit transaction successful for account: {}. New balance: {}", transaction.getAccountNumber(), accountBalanceResponse.currentBalance());
            transaction.setStatus("SUCCESS");
            transaction.setCreatedAt(Instant.now());
            transaction.setUpdatedAt(Instant.now());
            transaction.setBalanceAfterTransaction(accountBalanceResponse.currentBalance());

            transaction = transactionRepository.save(transaction);
        } else {
            logger.error("Debit transaction failed for account: {}. Account service did not return a valid response.", transaction.getAccountNumber());
            transaction.setStatus("FAILED");
            transaction.setFailureReason("Account service failed to update balance.");
        }


        return transaction;
    }

    public Transaction credit(Transaction transaction) {

        transaction.setTransactionId(generateTransactionId());
        transaction.setStatus("PENDING");
        transaction.setTransactionType("CREDIT");

        AccountBalanceResponse accountBalanceResponse = accountServiceClient.updateBalance(
                transaction.getAccountNumber(), transaction.getAmount());
        logger.info("Account service response for credit: {}", accountBalanceResponse);

        if (accountBalanceResponse != null) {
            logger.info("Credit transaction successful for account: {}. New balance: {}", transaction.getAccountNumber(), accountBalanceResponse.currentBalance());
            transaction.setStatus("SUCCESS");
            transaction.setCreatedAt(Instant.now());
            transaction.setUpdatedAt(Instant.now());
            transaction.setBalanceAfterTransaction(accountBalanceResponse.currentBalance());

            transaction = transactionRepository.save(transaction);
        } else {
            logger.error("Credit transaction failed for account: {}. Account service did not return a valid response.", transaction.getAccountNumber());
            transaction.setStatus("FAILED");
            transaction.setFailureReason("Account service failed to update balance.");
        }

        return transaction;
    }

    public TransferResponse transferAmount(TransferRequest transferRequest) {

        String transferId = generateTransferId();
        logger.info("Initiating transfer with ID: {} from account: {} to account: {} for amount: {}", transferId, transferRequest.debitFromAccount(), transferRequest.creditToAccount(), transferRequest.amount());

        Transaction debitRequest = Transaction.builder()
                .transferId(transferId)
                .accountNumber(transferRequest.debitFromAccount())
                .transactionType("DEBIT")
                .amount(transferRequest.amount())
                .currency("INR")
                .description("Transfer to account: " + transferRequest.creditToAccount())
                .idempotencyKey(transferRequest.idempotencyKey())
                .referenceNumber("TRANSFER-" + transferId)
                .channel(transferRequest.channel())
                .build();

        Transaction creditRequest = Transaction.builder()
                .transferId(transferId)
                .accountNumber(transferRequest.creditToAccount())
                .transactionType("CREDIT")
                .amount(transferRequest.amount())
                .currency("INR")
                .description("Transfer from account: " + transferRequest.debitFromAccount())
                .idempotencyKey(transferRequest.idempotencyKey())
                .referenceNumber("TRANSFER-" + transferId)
                .channel(transferRequest.channel())
                .build();

        Transaction debitTransaction = debit(debitRequest);
        if ("SUCCESS".equals(debitTransaction.getStatus())) {
            logger.info("Debit transaction successful for transfer ID: {}. Proceeding to credit account: {}", transferId, transferRequest.creditToAccount());
            Transaction creditTransaction = credit(creditRequest);
            if (!"SUCCESS".equals(creditTransaction.getStatus())) {
                logger.warn("Credit transaction failed for transfer ID: {}. Initiating reversal of debit transaction.", transferId);
                // Handle credit failure, possibly reverse the debit
                Transaction reverseDebitRequest = Transaction.builder()
                        .transferId(transferId)
                        .accountNumber(transferRequest.debitFromAccount())
                        .transactionType("CREDIT")
                        .amount(transferRequest.amount())
                        .currency("INR")
                        .description("Transfer to self: " + transferRequest.debitFromAccount())
                        .idempotencyKey(transferRequest.idempotencyKey())
                        .referenceNumber("TRANSFER-" + transferId)
                        .channel(transferRequest.channel())
                        .build();

                Transaction reverseTransaction = credit(reverseDebitRequest);
                if (!"SUCCESS".equals(reverseTransaction.getStatus())) {
                    logger.error("Failed to reverse debit transaction for transfer ID: {}. Manual intervention required.", transferId);
                    // If reversal fails, log the issue and notify support
                    Transaction reversalFailTransaction = Transaction.builder()
                            .transferId(transferId)
                            .status("FAILED")
                            .failureReason("Critical error: Failed to reverse debit transaction. Please contact support.")
                            .build();
                    transactionRepository.save(reversalFailTransaction);

                    return new TransferResponse(transferRequest, debitTransaction, reversalFailTransaction, Instant.now());
                }
                logger.info("Successfully reversed debit transaction for transfer ID: {} after credit failure.", transferId);

                Transaction reversalSuccessTransaction = Transaction.builder()
                        .transferId(transferId)
                        .status("SUCCESS")
                        .failureReason("Reversed debit transaction due to credit failure. Please check your account balance.")
                        .build();
                transactionRepository.save(reversalSuccessTransaction);

                return new TransferResponse(transferRequest, debitTransaction, reversalSuccessTransaction, Instant.now());
            }

            return new TransferResponse(transferRequest, debitTransaction, creditTransaction, Instant.now());
        } else {
            logger.error("Debit transaction failed for transfer ID: {}. Transfer aborted.", transferId);
            Transaction debitFailureTransaction = Transaction.builder()
                    .transferId(transferId)
                    .status("FAILED")
                    .failureReason("Debit transaction failed. Please check your balance or contact support.")
                    .build();
            transactionRepository.save(debitFailureTransaction);

            return new TransferResponse(transferRequest, debitFailureTransaction, null, Instant.now());
        }

    }


    public List<Transaction> getTransactionHistory(String accountNumber) {
        logger.info("Fetching transaction history for account number: {}", accountNumber);
        return transactionRepository.findByAccountNumber(accountNumber);
    }

    public Optional<Transaction> getTransactionById(String transactionId) {
        logger.info("Fetching transaction by ID: {}", transactionId);
        return transactionRepository.findByTransactionId(transactionId);
    }

    public List<Transaction> getAllTransactions() {
        logger.info("Fetching all transactions");
        return transactionRepository.findAll();
    }

    private String generateTransactionId() {
        logger.info("Generating unique transaction ID");
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateTransferId() {
        logger.info("Generating unique transfer ID");
        return "TRF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }


}
