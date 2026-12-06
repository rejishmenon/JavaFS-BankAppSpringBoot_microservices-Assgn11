package com.bankapp.accounts.service;

import com.bankapp.accounts.model.Account;
import com.bankapp.accounts.repository.AccountRepository;
import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.exceptions.AccountNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public List<AccountDTO> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AccountDTO getAccountById(Integer acctId) {
        Account account = accountRepository.findById(acctId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + acctId));
        return toDTO(account);
    }

    @Transactional
    public AccountDTO createAccount(AccountDTO dto) {
        Account account = new Account(null, dto.name(), dto.balance(), dto.pin());
        Account saved = accountRepository.save(account);
        return toDTO(saved);
    }

    @Transactional
    public AccountDTO updateBalance(Integer acctId, Double newBalance) {
        Account account = accountRepository.findById(acctId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + acctId));
        account.setBalance(newBalance);
        Account saved = accountRepository.save(account);
        return toDTO(saved);
    }

    @Transactional
    public void deleteAccount(Integer acctId) {
        Account account = accountRepository.findById(acctId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + acctId));
        accountRepository.delete(account);
    }

    private AccountDTO toDTO(Account account) {
        return new AccountDTO(
                account.getAcctId(),
                account.getName(),
                account.getBalance(),
                account.getPin()
        );
    }
}
