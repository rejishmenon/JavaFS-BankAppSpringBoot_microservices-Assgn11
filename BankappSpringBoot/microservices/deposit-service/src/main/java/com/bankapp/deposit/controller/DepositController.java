package com.bankapp.deposit.controller;

import com.bankapp.common.dto.AccountDTO;
import com.bankapp.common.dto.TransactionDTO;
import com.bankapp.deposit.service.DepositService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deposit")
public class DepositController {

    private final DepositService depositService;

    @Autowired
    public DepositController(DepositService depositService) {
        this.depositService = depositService;
    }

    @PostMapping("/{accountId}")
    public ResponseEntity<AccountDTO> deposit(@PathVariable Integer accountId,
                                              @Valid @RequestBody TransactionDTO request) {
        AccountDTO updated = depositService.deposit(accountId, request.amount());
        return ResponseEntity.ok(updated);
    }
}
