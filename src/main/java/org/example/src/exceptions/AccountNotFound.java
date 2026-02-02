package org.example.src.exceptions;

public class AccountNotFound extends BankException {
    public AccountNotFound(String message) {
        super(message);
    }
}
