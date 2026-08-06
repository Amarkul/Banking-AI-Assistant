package com.banking.account.service;

import com.banking.account.model.Account;
import com.banking.account.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public Account createAccount(Account account) {
        account.setCreatedAt(Instant.now());
        account.setOpenedAt(Instant.now());
        account.setUpdatedAt(Instant.now());
        account.setVersion(1L);
        return accountRepository.save(account);
    }

    public Optional<Account> getAccountById(String id) {
        return accountRepository.findById(id);
    }

    public Optional<Account> getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account updateAccount(String id, Account accountDetails) {
        Optional<Account> account = accountRepository.findById(id);
        if (account.isPresent()) {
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
        if (accountRepository.existsById(id)) {
            accountRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Account updateBalance(String accountNumber, BigDecimal amount) {
        Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
        if (account.isPresent()) {
            Account acc = account.get();
            acc.setCurrentBalance(acc.getCurrentBalance().add(amount));
            acc.setAvailableBalance(acc.getAvailableBalance().add(amount));
            acc.setUpdatedAt(Instant.now());

            return accountRepository.save(acc);
        }
        return null;
    }

}
