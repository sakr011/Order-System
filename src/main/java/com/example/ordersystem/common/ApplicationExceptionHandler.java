package com.example.ordersystem.common;

import java.time.LocalDateTime;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.*;
import org.webjars.NotFoundException;

@ControllerAdvice
public class ApplicationExceptionHandler extends BaseComponent {
    
    public Map<String, Object> getErrorResponse(HttpStatus httpStatus, String message) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", httpStatus.value());
        errorResponse.put("message", message);
        errorResponse.put("timestamp", LocalDateTime.now());
        return errorResponse;
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleException(NotFoundException ex) {

        LOGGER.error("NotFoundException occurred", ex);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(getErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Object> handleException(BadRequestException ex) {

        LOGGER.error("BadRequestException occurred", ex);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(getErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleException(RuntimeException ex) {

        LOGGER.error("RuntimeException occurred", ex);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(getErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage()));
    }

}
