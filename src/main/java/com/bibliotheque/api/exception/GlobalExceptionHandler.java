package com.bibliotheque.api.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> catchAny(Exception e) {
        ErrorResponseDto errorDTO = new ErrorResponseDto(
                e.getMessage(),
                "INTERNAL_SERVER_ERROR ",
                500
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDTO);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> catchAny(IllegalArgumentException e) {
        ErrorResponseDto errorDTO = new ErrorResponseDto(
                e.getMessage(),
                "INTERNAL_SERVER_ERROR",
                500
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDTO);
    }

    @ExceptionHandler(CustomExceptions.class)
    public ResponseEntity<ErrorResponseDto> catchCustomExceptions(CustomExceptions e) {
        ErrorResponseDto errorDTO = new ErrorResponseDto(e.getMessage(), e.getError(),  e.getHttpStatus());
        return ResponseEntity.status(HttpStatusCode.valueOf(e.getHttpStatus())).body(errorDTO);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponseDto> catchClassEnumNotDefinedException(ClassEnumNotDefinedException e) {
        ErrorResponseDto errorDTO = new ErrorResponseDto(
                e.getMessage(),
                "BAD_REQUEST",
                400
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDTO);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponseDto> catchUsernameNotFoundException(UsernameNotFoundException e) {

        ErrorResponseDto errorDTO = new ErrorResponseDto(
                e.getMessage(),
                "NOT_FOUND",
                404
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDTO);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> catchMethodArgumentNotValidException(MethodArgumentNotValidException e) {

        StringBuilder messageDynamique = new StringBuilder("Arguments invalides : ");


        e.getBindingResult().getFieldErrors().forEach(error -> {
            messageDynamique.append("[")
                    .append(error.getField())
                    .append(" : ")
                    .append(error.getDefaultMessage())
                    .append("] ");
        });

        ErrorResponseDto errorDTO = new ErrorResponseDto(
                messageDynamique.toString(),
                "INVALID_DATA",
                400
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDTO);
    }


    @ExceptionHandler(IllegalStatusTransitionException.class)
        public ResponseEntity<ErrorResponseDto> handleIllegalStatusTransition(IllegalStatusTransitionException ex) {

        ErrorResponseDto errorDTO = new ErrorResponseDto(
                ex.getMessage(),
                "BAD_REQUEST",
                400

        );
            return ResponseEntity.status(HttpStatus.CONFLICT).body(errorDTO);
        }


    @ExceptionHandler(ClassEnumNotDefinedException.class)
    public ResponseEntity<ErrorResponseDto> handleClassEnumNotDefinedException(ClassEnumNotDefinedException ex) {

        ErrorResponseDto errorDTO = new ErrorResponseDto(
                ex.getMessage(),
                "Classe non définie",
                400

        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorDTO);
    }
}



