package ru.example.vacationcalculator.exception;

/**
 * Custom exception for validation errors in vacation calculation requests.
 * Thrown when input parameters are invalid or missing required values.
 */
public class ValidationException extends RuntimeException {
    
    public ValidationException(String message) {
        super(message);
    }
    
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
