package com.example.bookapi.dto;

import java.time.LocalDateTime;

/**
 * ErrorResponse - A standardized error message format.
 * 
 * WHAT IS A DTO?
 * DTO = Data Transfer Object
 * - A simple class that just holds data
 * - No business logic, just fields + getters/setters
 * - Used to transfer data between layers
 * 
 * WHY DO WE NEED THIS?
 * - All errors follow same structure (predictable, easy to handle)
 * 
 * EXAMPLE OUTPUT:
 * {
 *   "timestamp": "2025-12-26T10:30:15",
 *   "status": 404,
 *   "error": "Not Found",
 *   "message": "Book not found with id: 999",
 *   "path": "/api/books/999"
 * }
 */
public class ErrorResponse {
    
    // ==================== FIELDS ====================
    
    private LocalDateTime timestamp;  // When error happened
    private int status;               // HTTP status code (404, 400, etc.)
    private String error;             // Error type ("Not Found", "Bad Request")
    private String message;           // Detailed explanation
    private String path;              // API endpoint that caused error
    
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Creates a new error response.
     * Auto-sets timestamp to current time.
     */
    public ErrorResponse(int status, String error, String message, String path) {
        this.timestamp = LocalDateTime.now();  // Auto-set current time
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }
    
    
    // ==================== GETTERS ====================
    // Spring uses these to convert object to JSON
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public int getStatus() {
        return status;
    }
    
    public String getError() {
        return error;
    }
    
    public String getMessage() {
        return message;
    }
    
    public String getPath() {
        return path;
    }
    
    
    // ==================== SETTERS ====================
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public void setStatus(int status) {
        this.status = status;
    }
    
    public void setError(String error) {
        this.error = error;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public void setPath(String path) {
        this.path = path;
    }
}