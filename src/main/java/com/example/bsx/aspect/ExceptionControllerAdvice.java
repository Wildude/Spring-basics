package com.example.bsx.aspect;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.bsx.Exception.NotEnoughMoneyException;
import com.example.bsx.model.ErrorDetails;

// a rest controller advice (aspect)
// manages exceptions thrown by controllers' (action)
@RestControllerAdvice
public class ExceptionControllerAdvice {
    // an exception handler method
    @ExceptionHandler (NotEnoughMoneyException.class)
    public ResponseEntity<ErrorDetails> exceptionNotEnoughMoneyHandler() {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setMessage("Not enough money to make payment");;
        return ResponseEntity
        .badRequest()
        .body(errorDetails);
    }
}
