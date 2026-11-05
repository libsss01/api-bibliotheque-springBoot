package com.bibliotheque.api.exception;

public class AgeRequirementNotMetException extends CustomExceptions {
    public AgeRequirementNotMetException(String message, String error) {
        super(message, error, 400);
    }
}
