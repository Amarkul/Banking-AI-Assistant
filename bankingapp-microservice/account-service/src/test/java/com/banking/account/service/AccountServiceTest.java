package com.banking.account.service;

import com.banking.account.model.Account;
import com.banking.account.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AccountServiceTest {

    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountRepository accountRepository;

    private Account testAccount;

    @BeforeEach
    public void setUp() {
        accountRepository.deleteAll();
        testAccount = new Account("ACC001", "John Doe", 5000.0, "Savings");
    }

    @Test
    public void testCreateAccount() {
        Account createdAccount = accountService.createAccount(testAccount);
        assertNotNull(createdAccount.getId());
        assertEquals("ACC001", createdAccount.getAccountNumber());
        assertEquals("John Doe", createdAccount.getCustomerName());
        assertEquals(5000.0, createdAccount.getBalance());
    }

    @Test
    public void testGetAccountById() {
        Account createdAccount = accountService.createAccount(testAccount);
        Optional<Account> retrievedAccount = accountService.getAccountById(createdAccount.getId());
        assertTrue(retrievedAccount.isPresent());
        assertEquals("ACC001", retrievedAccount.get().getAccountNumber());
    }

    @Test
    public void testGetAccountByNumber() {
        accountService.createAccount(testAccount);
        Optional<Account> retrievedAccount = accountService.getAccountByNumber("ACC001");
        assertTrue(retrievedAccount.isPresent());
        assertEquals("John Doe", retrievedAccount.get().getCustomerName());
    }

    @Test
    public void testUpdateBalance() {
        Account createdAccount = accountService.createAccount(testAccount);
        accountService.updateBalance("ACC001", 1000.0);
        Optional<Account> updatedAccount = accountService.getAccountById(createdAccount.getId());
        assertTrue(updatedAccount.isPresent());
        assertEquals(6000.0, updatedAccount.get().getBalance());
    }

    @Test
    public void testDeleteAccount() {
        Account createdAccount = accountService.createAccount(testAccount);
        boolean deleted = accountService.deleteAccount(createdAccount.getId());
        assertTrue(deleted);
        Optional<Account> deletedAccount = accountService.getAccountById(createdAccount.getId());
        assertFalse(deletedAccount.isPresent());
    }

}
