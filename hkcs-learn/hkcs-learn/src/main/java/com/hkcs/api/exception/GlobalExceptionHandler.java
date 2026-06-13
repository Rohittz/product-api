package com.hkcs.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/*
    Without this class, when something goes wrong, Spring either:
      - Shows a white error page
      - Returns a confusing 500 error with a stack trace

    @RestControllerAdvice lets us INTERCEPT exceptions from any controller
    and return a clean, readable JSON error response instead.

    Think of it as a "global catch block" for the entire app.
*/
@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
        Handles the case where someone asks for a product that doesn't exist.
        Returns 404 with a message.
    */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(RuntimeException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /*
        Handles validation failures (when @NotBlank, @Min etc. fail).
        Returns 400 with a map of which field failed and why.

        Example response:
        {
          "name": "Please provide a product name",
          "price": "Price can't be negative"
        }
    */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        // loop through all the field errors and collect them
        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    /*
        Handles business logic errors like "product name already exists".
        Returns 400.
    */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
