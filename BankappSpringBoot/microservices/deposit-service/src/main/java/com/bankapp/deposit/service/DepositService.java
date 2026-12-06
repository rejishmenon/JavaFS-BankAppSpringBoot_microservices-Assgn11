package com.bankapp.deposit.service;

import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.dto.BalanceUpdateDTO;
import com.bankapp.common.exceptions.AccountNotFoundException;
import com.bankapp.deposit.client.AccountClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepositService {

    private final AccountClient accountClient;

    @Autowired
    public DepositService(AccountClient accountClient) {
        this.accountClient = accountClient;
    }

    public AccountDTO deposit(Integer accountId, Double amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        AccountDTO account = accountClient.getAccount(accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account not found with id: " + accountId);
        }

        double newBalance = account.balance() + amount;
        return accountClient.updateBalance(accountId, new BalanceUpdateDTO(newBalance));
    }
}
