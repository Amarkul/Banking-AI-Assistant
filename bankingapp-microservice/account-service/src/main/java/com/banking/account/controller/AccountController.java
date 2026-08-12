package com.banking.account.controller;

import com.banking.account.model.Account;
import com.banking.account.model.AccountStatusResponse;
import com.banking.account.model.BalanceResponseDTO;
import com.banking.account.service.AccountService;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(AccountController.class);
    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        logger.info("Creating account for customerId: {}", account.getCustomerId());
        Account createdAccount = accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable String id) {
        logger.info("Fetching account with id: {}", id);
        Optional<Account> account = accountService.getAccountById(id);
        return account.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping("/number/{accountNumber}")
    public ResponseEntity<Account> getAccountByNumber(@PathVariable String accountNumber) {
        logger.info("Fetching account with accountNumber: {}", accountNumber);
        Optional<Account> account = accountService.getAccountByNumber(accountNumber);
        return account.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        logger.info("Fetching all accounts");
        List<Account> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@PathVariable String id, @RequestBody Account accountDetails) {
        logger.info("Updating account with id: {}", id);
        Account updatedAccount = accountService.updateAccount(id, accountDetails);
        if (updatedAccount != null) {
            return ResponseEntity.ok(updatedAccount);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String id) {
        logger.info("Deleting account with id: {}", id);
        boolean deleted = accountService.deleteAccount(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping("/{accountNumber}/updateBalance")
    public ResponseEntity<Account> updateBalance(@PathVariable String accountNumber, @RequestParam BigDecimal amount) {
        logger.info("Updating balance for accountNumber: {} with amount: {}", accountNumber, amount);
        Account account = accountService.updateBalance(accountNumber, amount);
        return ResponseEntity.ok(account);
    }

    @PatchMapping("/{accountNumber}/updateStatus")
    public ResponseEntity<Account> updateStatus(@PathVariable String accountNumber, @RequestParam String status) {
        logger.info("Updating status for accountNumber: {} to status: {}", accountNumber, status);
        Account account = accountService.updateStatus(accountNumber, status);
        return ResponseEntity.ok(account);
    }

    @GetMapping("/{accountNumber}/getStatus")
    public ResponseEntity<AccountStatusResponse> getStatus(@PathVariable String accountNumber) {
        logger.info("Fetching status for accountNumber: {}", accountNumber);
        AccountStatusResponse status = accountService.getStatus(accountNumber);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<BalanceResponseDTO> getBalance(@PathVariable String accountNumber) {
        logger.info("Fetching balance for accountNumber: {}", accountNumber);
        return ResponseEntity.ok(accountService.getBalance(accountNumber));
    }


    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Account Service is running");
    }

}
