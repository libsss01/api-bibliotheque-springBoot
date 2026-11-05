package com.bibliotheque.api.exception;

public class UsernameNotFoundException extends CustomExceptions{
    public UsernameNotFoundException(String message, String error, int httpStatus) {
        super(message, error, httpStatus);
    }
}
