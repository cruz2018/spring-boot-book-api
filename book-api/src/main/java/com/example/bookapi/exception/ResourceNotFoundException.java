package com.example.bookapi.exception;

/**
 * Custom exception thrown when a requested resource (e.g., Book) is not found.
 * 
 * WHY RuntimeException?
 * - Unchecked exception (no need for try-catch everywhere)
 * - Spring automatically converts it to HTTP errors
 * 
 * USAGE:
 * throw new ResourceNotFoundException("Book not found with id: 999");
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Constructor that accepts a custom error message.
     * 
     * @param message The error message (e.g., "Book not found with id: 999")
     */
    public ResourceNotFoundException(String message) {
        super(message);  // Pass message to parent RuntimeException
    }
}
