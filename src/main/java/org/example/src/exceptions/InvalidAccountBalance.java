package org.example.src.exceptions;

public class InvalidAccountBalance extends BankException {
    public InvalidAccountBalance(String message) {
        super(message);
    }
}
