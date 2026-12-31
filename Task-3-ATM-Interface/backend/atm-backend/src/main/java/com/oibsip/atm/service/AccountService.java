package com.oibsip.atm.service;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionService transactionService;

    public AccountService(AccountRepository accountRepository,
                          TransactionService transactionService) {
        this.accountRepository = accountRepository;
        this.transactionService = transactionService;
    }

    public Account getAccount(String userId) {
        return accountRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));
    }

    @Transactional
    public Account deposit(String userId, BigDecimal amount) {

        validateAmount(amount);

        Account account = getAccount(userId);

        account.setBalance(account.getBalance().add(amount));

        Account savedAccount = accountRepository.save(account);

        transactionService.recordTransaction(
                savedAccount, "DEPOSIT", amount, "Money deposited"
        );

        return savedAccount;
    }

    @Transactional
    public Account withdraw(String userId, BigDecimal amount) {

        validateAmount(amount);

        Account account = getAccount(userId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        Account savedAccount = accountRepository.save(account);

        transactionService.recordTransaction(
                savedAccount, "WITHDRAWAL", amount, "Money withdrawn"
        );

        return savedAccount;
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Enter a valid amount");
        }
    }
    @Transactional
    public void transfer(String senderId, String receiverId, BigDecimal amount) {

        validateAmount(amount);

        if (senderId.equals(receiverId)) {
            throw new RuntimeException("Cannot transfer to the same account");
        }

        Account sender = getAccount(senderId);
        Account receiver = getAccount(receiverId);

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        transactionService.recordTransaction(
                sender, "TRANSFER_SENT", amount,
                "Transferred to " + receiverId
        );

        transactionService.recordTransaction(
                receiver, "TRANSFER_RECEIVED", amount,
                "Received from " + senderId
        );
    }
}