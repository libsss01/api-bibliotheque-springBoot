package com.bibliotheque.api.exception;

public class ClassEnumNotDefinedException extends CustomExceptions{
    public ClassEnumNotDefinedException(String message) {
        super(message);
    }

    public ClassEnumNotDefinedException(String message, String error, int httpStatus) {
        super(message, error, httpStatus);
    }
}
