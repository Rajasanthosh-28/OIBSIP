package com.oibsip.atm.controller;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Account account = authService.login(
                request.userId(),
                request.pin()
        );

        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "userId", account.getUserId(),
                "accountHolder", account.getAccountHolder(),
                "balance", account.getBalance()
        ));
    }

    public record LoginRequest(String userId, String pin) {
    }
}