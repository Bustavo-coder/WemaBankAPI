package org.example.src.exceptions;

public class InvalidAccountTypeException extends BankException {
    public InvalidAccountTypeException(String message) {
        super(message);
    }
}
