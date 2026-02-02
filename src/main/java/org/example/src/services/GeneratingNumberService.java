package org.example.src.services;

import org.example.src.data.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class GeneratingNumberService {
    @Autowired
    private  AccountRepository accountRepository;
    @Bean
    public String generateAccountNumber() {
        StringBuilder accountNumber = new StringBuilder("08");
        do{
            SecureRandom random = new SecureRandom();
            accountNumber.append(random.nextInt(1_000_0000));
        }while (accountRepository.existsByAccountNumber(String.valueOf(accountNumber)));
        return accountNumber.toString();
    }

}
