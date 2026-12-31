package com.oibsip.atm.service;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.repository.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AccountRepository accountRepository,
                       PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Account login(String userId, String pin) {

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException("Invalid User ID or PIN"));

        if (!passwordEncoder.matches(pin, account.getPinHash())) {
            throw new RuntimeException("Invalid User ID or PIN");
        }

        return account;
    }
}