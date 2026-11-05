package com.bibliotheque.api.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponseDto{
    private String message;
    private String error;
    private int httpStatus;

}
