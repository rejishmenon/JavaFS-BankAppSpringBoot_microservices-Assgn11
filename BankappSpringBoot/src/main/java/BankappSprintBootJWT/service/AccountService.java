package BankappSprintBootJWT.service;

import BankappSprintBootJWT.exceptions.AccountDeletionException;
import BankappSprintBootJWT.exceptions.AccountNotFoundException;
import BankappSprintBootJWT.exceptions.InsufficientFundsException;
import BankappSprintBootJWT.exceptions.InvalidCredentialsException;
import BankappSprintBootJWT.model.Account;
import BankappSprintBootJWT.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account createAccount(Account account) {

        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public Account getAccountById(int acctId) {
        return accountRepository.findById(acctId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + acctId));
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {

        return accountRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Account authenticate(int acctId, int pin) {
        Account account = getAccountById(acctId);
        if (account.getPin() != pin) {
            throw new InvalidCredentialsException("Invalid account id or PIN");
        }
        return account;
    }

    @Transactional
    public void deleteAccount(int acctId) {
        Account account = getAccountById(acctId);
        try {
            accountRepository.delete(account);
        } catch (Exception e) {
            throw new AccountDeletionException("Failed to delete account " + acctId + ": " + e.getMessage());
        }
    }

    @Transactional
    public Account deposit(int acctId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        Account account = getAccountById(acctId);
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(int acctId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        Account account = getAccountById(acctId);
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + acctId);
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    @Transactional
    public void transfer(int fromAcctId, int toAcctId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        Account from = getAccountById(fromAcctId);
        Account to = getAccountById(toAcctId);
        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + fromAcctId);
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);
    }
}
