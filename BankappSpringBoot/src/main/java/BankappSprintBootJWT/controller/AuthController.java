package BankappSprintBootJWT.controller;

import BankappSprintBootJWT.dto.AuthResponse;
import BankappSprintBootJWT.dto.LoginRequest;
import BankappSprintBootJWT.model.Account;
import BankappSprintBootJWT.security.JwtUtil;
import BankappSprintBootJWT.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AccountService accountService;
    private final JwtUtil jwtUtil;

    public AuthController(AccountService accountService, JwtUtil jwtUtil) {
        this.accountService = accountService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        Account account = accountService.authenticate(request.accountId(), request.pin());
        String token = jwtUtil.generateToken(account.getAcct_id());
        return ResponseEntity.ok(new AuthResponse(token, account.getAcct_id(), account.getName()));
    }
}
