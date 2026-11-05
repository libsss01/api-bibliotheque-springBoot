package com.bibliotheque.api.exception;


public class ResourceNotFoundException extends CustomExceptions{
    public ResourceNotFoundException(String message,  String error) {
        super(message, error, 404);
    }
}
