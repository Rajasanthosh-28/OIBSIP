package com.oibsip.atm.controller;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.model.Transaction;
import com.oibsip.atm.service.AccountService;
import com.oibsip.atm.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    public TransactionController(
            AccountService accountService,
            TransactionService transactionService) {

        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @GetMapping("/{userId}")
    public List<Transaction> getHistory(@PathVariable String userId) {

        Account account = accountService.getAccount(userId);

        return transactionService.getTransactionHistory(account);
    }
}