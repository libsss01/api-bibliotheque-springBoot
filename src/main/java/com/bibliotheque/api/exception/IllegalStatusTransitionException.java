package com.bibliotheque.api.exception;

public class IllegalStatusTransitionException extends CustomExceptions{


    public IllegalStatusTransitionException(String message, String error) {
        super(message, error, 400);
    }
}
