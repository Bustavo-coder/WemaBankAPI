package org.example.src.data.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document("Account")
@Builder
@Jacksonized
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    @Id
    private String id;
    private Instant dateCreated;
    private AccountType accountType;
    private String userId;
    private String password;
    private long transactionCount;
    private BigDecimal balance;
    private String accountNumber;
}
