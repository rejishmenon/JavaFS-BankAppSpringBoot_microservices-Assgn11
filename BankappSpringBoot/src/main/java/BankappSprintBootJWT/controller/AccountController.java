package BankappSprintBootJWT.controller;

import BankappSprintBootJWT.dto.AccountRequestDTO;
import BankappSprintBootJWT.dto.TransactionDTO;
import BankappSprintBootJWT.dto.TransferDTO;
import BankappSprintBootJWT.model.Account;
import BankappSprintBootJWT.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody AccountRequestDTO request) {
        Account account = new Account(0, request.name(), request.balance(), request.pin());
        Account saved = accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable int id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable int id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable int id, @Valid @RequestBody TransactionDTO request) {
        return ResponseEntity.ok(accountService.deposit(id, request.amount()));
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable int id, @Valid @RequestBody TransactionDTO request) {
        return ResponseEntity.ok(accountService.withdraw(id, request.amount()));
    }

    @PostMapping("/{id}/transfer")
    public ResponseEntity<Void> transfer(@PathVariable int id, @Valid @RequestBody TransferDTO request) {
        accountService.transfer(id, request.toAccountId(), request.amount());
        return ResponseEntity.ok().build();
    }
}
