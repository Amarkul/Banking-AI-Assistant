package com.banking.account.service;

import com.banking.account.model.Account;
import com.banking.account.model.AccountStatusResponse;
import com.banking.account.model.BalanceResponseDTO;
import com.banking.account.repository.AccountRepository;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(AccountService.class);
    @Autowired
    private AccountRepository accountRepository;

    public Account createAccount(Account account) {
        logger.info("Creating account for customerId: {}", account.getCustomerId());
        account.setCreatedAt(Instant.now());
        account.setOpenedAt(Instant.now());
        account.setUpdatedAt(Instant.now());
        account.setVersion(1L);
        return accountRepository.save(account);
    }

    public Optional<Account> getAccountById(String id) {
        logger.info("Fetching account with id: {}", id);
        return accountRepository.findById(id);
    }

    public Optional<Account> getAccountByNumber(String accountNumber) {
        logger.info("Fetching account with accountNumber: {}", accountNumber);
        return accountRepository.findByAccountNumber(accountNumber);
    }

    public List<Account> getAllAccounts() {
        logger.info("Fetching all accounts");
        return accountRepository.findAll();
    }

    public Account updateAccount(String id, Account accountDetails) {
        logger.info("Updating account with id: {}", id);
        Optional<Account> account = accountRepository.findById(id);
        if (account.isPresent()) {
            logger.info("Account found, updating details for account id: {}", id);
            Account acc = account.get();

            /* acc.setAccountNumber(accountDetails.getAccountNumber());
            acc.setCustomerId(accountDetails.getCustomerId());
            acc.setCurrency(accountDetails.getCurrency());
            acc.setAccountType(accountDetails.getAccountType());
            acc.setStatus(accountDetails.getStatus()); */

            acc.setCurrentBalance(accountDetails.getCurrentBalance());
            acc.setAvailableBalance(accountDetails.getAvailableBalance());
            acc.setHeldBalance(accountDetails.getHeldBalance());

            /* acc.setBranchCode(accountDetails.getBranchCode());
            acc.setVersion(accountDetails.getVersion());
            acc.setOpenedAt(accountDetails.getOpenedAt());
            acc.setCreatedAt(accountDetails.getCreatedAt()); */
            acc.setUpdatedAt(accountDetails.getUpdatedAt());

            return accountRepository.save(acc);
        }
        return null;
    }

    public boolean deleteAccount(String id) {
        logger.info("Deleting account with id: {}", id);
        if (accountRepository.existsById(id)) {
            accountRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Account updateBalance(String accountNumber, BigDecimal amount) {
        logger.info("Updating balance for accountNumber: {} with amount: {}", accountNumber, amount);
        Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
        if (account.isPresent() && account.get().getStatus().equalsIgnoreCase("ACTIVE")) {
            logger.info("Account found and status is ACTIVE, updating balance for accountNumber: {}", accountNumber);
            Account acc = account.get();
            acc.setCurrentBalance(acc.getCurrentBalance().add(amount));
            acc.setAvailableBalance(acc.getAvailableBalance().add(amount));
            acc.setUpdatedAt(Instant.now());

            return accountRepository.save(acc);
        }
        return null;
    }

    public Account updateStatus(String accountNumber, String status) {

        logger.info("Updating status for accountNumber: {} to status: {}", accountNumber, status);
        Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
        if (account.isPresent()) {
            logger.info("Account found, updating status for accountNumber: {}", accountNumber);
            Account acc = account.get();
            acc.setStatus(status); // ACTIVE, FROZEN, DORMANT, CLOSED
            acc.setUpdatedAt(Instant.now());

            return accountRepository.save(acc);
        }
        return null;
    }

    public BalanceResponseDTO getBalance(String accountNumber) {

        logger.info("Fetching balance for accountNumber: {}", accountNumber);
        Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
        if (account.isPresent()) {
            logger.info("Account found, returning balance for accountNumber: {}", accountNumber);
            Account acc = account.get();
            return BalanceResponseDTO.builder()
                    .currentBalance(acc.getCurrentBalance())
                    .availableBalance(acc.getAvailableBalance())
                    .heldBalance(acc.getHeldBalance())
                    .currency(acc.getCurrency())
                    .accountNumber(acc.getAccountNumber())
                    .build();
        }
        return null;
    }

    public AccountStatusResponse getStatus(String accountNumber) {
        logger.info("Fetching status for accountNumber: {}", accountNumber);
        Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
        if (account.isPresent()) {
            logger.info("Account found, returning status for accountNumber: {}", accountNumber);
            Account acc = account.get();
            return AccountStatusResponse.builder()
                    .accountNumber(acc.getAccountNumber())
                    .status(acc.getStatus())
                    .build();
        }
        return null;
    }
}
