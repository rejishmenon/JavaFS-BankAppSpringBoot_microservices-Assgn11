package com.bankapp.withdraw.service;

import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.dto.BalanceUpdateDTO;
import com.bankapp.common.exceptions.AccountNotFoundException;
import com.bankapp.common.exceptions.InsufficientFundsException;
import com.bankapp.withdraw.client.AccountClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WithdrawService {

    private final AccountClient accountClient;

    @Autowired
    public WithdrawService(AccountClient accountClient) {
        this.accountClient = accountClient;
    }

    public AccountDTO withdraw(Integer accountId, Double amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }

        AccountDTO account = accountClient.getAccount(accountId);
        if (account == null) {
            throw new AccountNotFoundException("Account not found with id: " + accountId);
        }

        if (account.balance() < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + accountId);
        }

        double newBalance = account.balance() - amount;
        return accountClient.updateBalance(accountId, new BalanceUpdateDTO(newBalance));
    }
}
