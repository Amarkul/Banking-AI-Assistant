package com.banking.transaction.service;

import com.banking.transaction.client.AccountServiceClient;
import com.banking.transaction.model.Transaction;
import com.banking.transaction.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountServiceClient accountServiceClient;

    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction debit(String accountNumber, Double amount, String description) {
        boolean balanceUpdated = accountServiceClient.updateBalance(accountNumber, -amount);
        Transaction transaction = new Transaction(accountNumber, "DEBIT", -amount, description);
        transaction = transactionRepository.save(transaction);
        if (!balanceUpdated) {
            transaction.setDescription(transaction.getDescription() + " [account sync pending]");
        }
        return transaction;
    }

    public Transaction credit(String accountNumber, Double amount, String description) {
        boolean balanceUpdated = accountServiceClient.updateBalance(accountNumber, amount);
        Transaction transaction = new Transaction(accountNumber, "CREDIT", amount, description);
        transaction = transactionRepository.save(transaction);
        if (!balanceUpdated) {
            transaction.setDescription(transaction.getDescription() + " [account sync pending]");
        }
        return transaction;
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }

    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

}
