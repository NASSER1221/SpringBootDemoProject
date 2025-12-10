package com.example.MySQLIntegration.Exceptions;

public class InvalidEntityInsertion extends RuntimeException {
    public InvalidEntityInsertion(String message) {
        super(message);
    }
}
