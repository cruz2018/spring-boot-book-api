package com.example.bookapi;

import com.example.bookapi.dto.ErrorResponse;
import com.example.bookapi.exception.ResourceNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * GlobalExceptionHandler - Catches exceptions and returns formatted error responses.
 * 
 * WHAT IS @ControllerAdvice?
 * - Applies to ALL controllers in the application
 * - Catches exceptions thrown anywhere in your API
 * - Centralizes error handling (one place for all error logic)
 * 
 * EVOLUTION:
 * v1: Only handled validation errors (MethodArgumentNotValidException)
 * v2: Now also handles ResourceNotFoundException (404 errors)
 * 
 * HOW IT WORKS:
 * 1. Exception thrown somewhere (e.g., BookService throws ResourceNotFoundException)
 * 2. Spring catches it and looks for @ExceptionHandler method
 * 3. Finds matching handler based on exception type
 * 4. Handler creates ErrorResponse and returns it
 * 5. Spring converts ErrorResponse to JSON and sends to user
 */
@ControllerAdvice  // This annotation makes it global
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    // ==================== HANDLER 1: VALIDATION ERRORS ====================
    
    /**
     * Handles validation errors (e.g., empty title, title too long).
     * 
     * TRIGGERED BY:
     * - @NotBlank validation fails
     * - @Size validation fails
     * - Any @Valid annotation catches bad data
     * 
     * RETURNS:
     * HTTP 400 Bad Request with field-specific error messages
     * Example: {"title": "Title is mandatory", "author": "Author is mandatory"}
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    
    
    // ==================== HANDLER 2: RESOURCE NOT FOUND ====================
    
    /**
     * Handles ResourceNotFoundException (e.g., book with ID 999 doesn't exist).
     * 
     * TRIGGERED BY:
     * - BookService.getBookById(999) throws ResourceNotFoundException
     * - BookService.updateBook(999, ...) throws ResourceNotFoundException
     * - BookService.deleteBook(999) throws ResourceNotFoundException
     * 
     * RETURNS:
     * HTTP 404 Not Found with ErrorResponse format
     * 
     * FLOW:
     * 1. BookService throws: new ResourceNotFoundException("Book not found with id: 999")
     * 2. Spring catches it and calls this method
     * 3. We create ErrorResponse object
     * 4. Return ResponseEntity with 404 status
     * 5. Spring converts ErrorResponse to JSON
     */
    @ExceptionHandler(ResourceNotFoundException.class)  // This tells Spring: "When ResourceNotFoundException happens, call this method"
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex,  // The exception object (contains the message)
            WebRequest request) {          // Info about the HTTP request
        
        // Extract the path from request
        // request.getDescription(false) returns "uri=/api/books/999"
        // We remove "uri=" to get just "/api/books/999"
        String path = request.getDescription(false).replace("uri=", "");
        
        // Create ErrorResponse object
        ErrorResponse errorResponse = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),  // 404
            "Not Found",                    // Error type
            ex.getMessage(),                // "Book not found with id: 999"
            path                            // "/api/books/999"
        );
        
        // Return ResponseEntity with:
        // - Body: errorResponse (will be converted to JSON)
        // - Status: 404 NOT_FOUND
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
