package com.yandrocode.sisbook.exceptios;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;


@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFound(ResourceNotFoundException ex) {
       ErrorDetails body = new ErrorDetails(
               LocalDateTime.now(),
               ex.getMessage(),
               HttpStatus.NOT_FOUND.value()
       );
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

}
