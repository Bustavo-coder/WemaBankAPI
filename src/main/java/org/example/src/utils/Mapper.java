package org.example.src.utils;

import org.example.src.data.model.Transaction;
import org.example.src.data.model.TransactionStatus;
import org.example.src.data.model.User;
import org.example.src.dto.request.RegisterUserRequest;

import java.math.BigDecimal;
import java.time.Instant;

public class Mapper {
    public static User map(RegisterUserRequest request) {
         return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }
public static Transaction map(String amount,String senderAccountNumber,String receiverAccountNumber, BigDecimal transactionFee, BigDecimal percentageFee,BigDecimal totalAmount) {
        return Transaction.builder().
                dateCreated(Instant.now()).
                amount(new BigDecimal(amount)).status(TransactionStatus.PENDING).
                senderAccountNumber(senderAccountNumber).
                receiverAccountNumber(receiverAccountNumber).
                transactionFee(transactionFee).
                percentageFee(percentageFee).
                totalAmount(totalAmount).
                build();
}
}
