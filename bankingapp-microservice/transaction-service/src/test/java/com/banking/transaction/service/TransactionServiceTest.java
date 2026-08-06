package com.banking.transaction.service;

import com.banking.transaction.model.Transaction;
import com.banking.transaction.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;

    @BeforeEach
    public void setUp() {
        transactionRepository.deleteAll();
    }

    @Test
    public void testDebit() {
        Transaction transaction = transactionService.debit("ACC001", 500.0, "Withdrawal");
        assertNotNull(transaction.getId());
        assertEquals("ACC001", transaction.getAccountNumber());
        assertEquals("DEBIT", transaction.getTransactionType());
        assertEquals(-500.0, transaction.getAmount());
    }

    @Test
    public void testCredit() {
        Transaction transaction = transactionService.credit("ACC001", 1000.0, "Deposit");
        assertNotNull(transaction.getId());
        assertEquals("ACC001", transaction.getAccountNumber());
        assertEquals("CREDIT", transaction.getTransactionType());
        assertEquals(1000.0, transaction.getAmount());
    }

    @Test
    public void testGetTransactionHistory() {
        transactionService.debit("ACC001", 500.0, "Withdrawal");
        transactionService.credit("ACC001", 1000.0, "Deposit");
        List<Transaction> history = transactionService.getTransactionHistory("ACC001");
        assertEquals(2, history.size());
    }

    @Test
    public void testGetTransactionById() {
        Transaction transaction = transactionService.credit("ACC001", 1000.0, "Deposit");
        Optional<Transaction> retrievedTransaction = transactionService.getTransactionById(transaction.getId());
        assertTrue(retrievedTransaction.isPresent());
        assertEquals(1000.0, retrievedTransaction.get().getAmount());
    }

}
