package com.oibsip.atm.service;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.model.Transaction;
import com.oibsip.atm.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public void recordTransaction(Account account, String type,
                                  BigDecimal amount, String description) {

        Transaction transaction = new Transaction(
                account, type, amount, description
        );

        transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionHistory(Account account) {

        return transactionRepository
                .findByAccountOrderByTransactionDateDesc(account);
    }
}