package com.oibsip.atm.controller;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getAccount(@PathVariable String userId) {

        Account account = accountService.getAccount(userId);

        return ResponseEntity.ok(Map.of(
                "userId", account.getUserId(),
                "accountHolder", account.getAccountHolder(),
                "balance", account.getBalance()
        ));
    }

    @PostMapping("/{userId}/deposit")
    public ResponseEntity<?> deposit(
            @PathVariable String userId,
            @RequestBody AmountRequest request) {

        Account account = accountService.deposit(
                userId, request.amount()
        );

        return ResponseEntity.ok(Map.of(
                "message", "Deposit successful",
                "balance", account.getBalance()
        ));
    }

    @PostMapping("/{userId}/withdraw")
    public ResponseEntity<?> withdraw(
            @PathVariable String userId,
            @RequestBody AmountRequest request) {

        Account account = accountService.withdraw(
                userId, request.amount()
        );

        return ResponseEntity.ok(Map.of(
                "message", "Withdrawal successful",
                "balance", account.getBalance()
        ));
    }

    public record AmountRequest(BigDecimal amount) {
    }
    @PostMapping("/{userId}/transfer")
    public Account transfer(
            @PathVariable String userId,
            @RequestBody TransferRequest request) {

        accountService.transfer(
                userId,
                request.receiverId(),
                request.amount()
        );

        return accountService.getAccount(userId);
    }

    public record TransferRequest(
            String receiverId,
            BigDecimal amount
    ) {}
}