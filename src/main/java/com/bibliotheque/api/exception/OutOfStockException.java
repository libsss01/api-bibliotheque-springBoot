package com.bibliotheque.api.exception;

public class OutOfStockException extends CustomExceptions {
    public OutOfStockException(String message, String error) {
        super(message, error, 400);
    }
}
