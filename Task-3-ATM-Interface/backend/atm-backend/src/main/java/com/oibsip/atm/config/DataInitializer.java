package com.oibsip.atm.config;

import com.oibsip.atm.model.Account;
import com.oibsip.atm.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeAccounts(
            AccountRepository repository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (repository.count() == 0) {

                repository.save(new Account(
                        "USER001",
                        passwordEncoder.encode("1234"),
                        "Raj",
                        new BigDecimal("10000")
                ));

                repository.save(new Account(
                        "USER002",
                        passwordEncoder.encode("5678"),
                        "Arun",
                        new BigDecimal("15000")
                ));

                repository.save(new Account(
                        "USER003",
                        passwordEncoder.encode("9012"),
                        "Kumar",
                        new BigDecimal("20000")
                ));
            }
        };
    }
}