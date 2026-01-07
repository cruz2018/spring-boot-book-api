package com.example.bookapi.unit.exception;

import com.example.bookapi.dto.ErrorResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for ErrorResponse DTO.
 * 
 * Tests all getters, setters, and constructor to ensure the DTO
 * correctly holds and transfers error information.
 */
class ErrorResponseTest {
    
    // Print a summary after each test for better output
    @org.junit.jupiter.api.AfterEach
    void afterEachTest(org.junit.jupiter.api.TestInfo testInfo) {
        System.out.println(">>> FINISHED: " + testInfo.getDisplayName() + " <<<\n");
    }
    
    /**
     * Test that the constructor sets all fields correctly and auto-generates timestamp.
     */
    @Test
    @DisplayName("Should create ErrorResponse with all fields set")
    void testConstructorSetsAllFields() {
        // Arrange
        int status = 404;
        String error = "Not Found";
        String message = "Resource not found";
        String path = "/api/books/999";
        
        // Act
        ErrorResponse response = new ErrorResponse(status, error, message, path);
        
        // Assert
        assertThat(response.getStatus()).isEqualTo(status);
        assertThat(response.getError()).isEqualTo(error);
        assertThat(response.getMessage()).isEqualTo(message);
        assertThat(response.getPath()).isEqualTo(path);
        assertThat(response.getTimestamp()).isNotNull();
        assertThat(response.getTimestamp()).isBeforeOrEqualTo(LocalDateTime.now());
    }
    
    /**
     * Test that all setters work correctly.
     */
    @Test
    @DisplayName("Should set all fields using setters")
    void testAllSetters() {
        // Arrange
        ErrorResponse response = new ErrorResponse(400, "Bad Request", "Initial message", "/initial");
        LocalDateTime newTimestamp = LocalDateTime.now().minusHours(1);
        
        // Act
        response.setTimestamp(newTimestamp);
        response.setStatus(500);
        response.setError("Internal Server Error");
        response.setMessage("Updated message");
        response.setPath("/updated");
        
        // Assert
        assertThat(response.getTimestamp()).isEqualTo(newTimestamp);
        assertThat(response.getStatus()).isEqualTo(500);
        assertThat(response.getError()).isEqualTo("Internal Server Error");
        assertThat(response.getMessage()).isEqualTo("Updated message");
        assertThat(response.getPath()).isEqualTo("/updated");
    }
    
    /**
     * Test ErrorResponse with different HTTP status codes.
     */
    @Test
    @DisplayName("Should handle different HTTP status codes")
    void testDifferentStatusCodes() {
        // Test 400 Bad Request
        ErrorResponse badRequest = new ErrorResponse(400, "Bad Request", "Invalid input", "/api/books");
        assertThat(badRequest.getStatus()).isEqualTo(400);
        
        // Test 404 Not Found
        ErrorResponse notFound = new ErrorResponse(404, "Not Found", "Book not found", "/api/books/1");
        assertThat(notFound.getStatus()).isEqualTo(404);
        
        // Test 500 Internal Server Error
        ErrorResponse serverError = new ErrorResponse(500, "Internal Server Error", "Unexpected error", "/api/books");
        assertThat(serverError.getStatus()).isEqualTo(500);
    }
    
    /**
     * Test that timestamp is automatically set to current time.
     */
    @Test
    @DisplayName("Should auto-generate timestamp on creation")
    void testTimestampAutoGeneration() {
        // Arrange
        LocalDateTime before = LocalDateTime.now();
        
        // Act
        ErrorResponse response = new ErrorResponse(404, "Not Found", "Test", "/test");
        
        // Arrange
        LocalDateTime after = LocalDateTime.now();
        
        // Assert
        assertThat(response.getTimestamp()).isNotNull();
        assertThat(response.getTimestamp()).isBetween(before, after);
    }
}
