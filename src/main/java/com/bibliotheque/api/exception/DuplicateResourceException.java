package com.bibliotheque.api.exception;


public class DuplicateResourceException extends CustomExceptions{
    public DuplicateResourceException(String message,  String error) {
        super(message, error, 409);
    }
}
