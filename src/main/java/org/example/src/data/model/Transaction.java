package org.example.src.data.model;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document("transactions")
@Builder
@Jacksonized
public class Transaction {
    @Id
    private String id;
    private String senderAccountNumber;
    private String receiverAccountNumber;
    private BigDecimal amount;
    private BigDecimal transactionFee;
    private BigDecimal percentageFee;
    private Instant dateCreated;
    private TransactionStatus status;
    private BigDecimal totalAmount;
    private TransactionType type;
}
