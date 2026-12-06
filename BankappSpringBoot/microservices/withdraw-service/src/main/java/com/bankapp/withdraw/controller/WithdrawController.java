package com.bankapp.withdraw.controller;

import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.dto.TransactionDTO;
import com.bankapp.withdraw.service.WithdrawService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {

    private final WithdrawService withdrawService;

    @Autowired
    public WithdrawController(WithdrawService withdrawService) {
        this.withdrawService = withdrawService;
    }

    @PostMapping("/{accountId}")
    public ResponseEntity<AccountDTO> withdraw(@PathVariable Integer accountId,
                                               @Valid @RequestBody TransactionDTO request) {
        AccountDTO updated = withdrawService.withdraw(accountId, request.amount());
        return ResponseEntity.ok(updated);
    }
}
