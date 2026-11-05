package com.bibliotheque.api.exception;

import lombok.Getter;

@Getter
public class CustomExceptions extends RuntimeException{
    private int httpStatus;
    String error;

    public CustomExceptions(String message){
        super(message);
    }

    public CustomExceptions(String message, String error, int httpStatus){
        super(message);
        this.error = error;
        this.httpStatus = httpStatus;
    }

}
