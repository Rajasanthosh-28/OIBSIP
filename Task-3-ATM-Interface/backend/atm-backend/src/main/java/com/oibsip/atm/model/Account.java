package com.oibsip.atm.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userId;

    @Column(nullable = false)
    private String pinHash;

    private String accountHolder;

    private BigDecimal balance;

    public Account() {
    }

    public Account(String userId, String pinHash,
                   String accountHolder, BigDecimal balance) {
        this.userId = userId;
        this.pinHash = pinHash;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getPinHash() {
        return pinHash;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}