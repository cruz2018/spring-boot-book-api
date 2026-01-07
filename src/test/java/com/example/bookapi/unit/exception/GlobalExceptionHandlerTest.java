package com.example.bookapi.unit.exception;

import com.example.bookapi.GlobalExceptionHandler;
import com.example.bookapi.dto.ErrorResponse;
import com.example.bookapi.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {
    /**
     * Test scenario: Simulate a user requesting a book that does not exist (ID 123).
     * This test verifies that the GlobalExceptionHandler returns:
     * - HTTP 404 status
     * - An ErrorResponse with the correct status, error type, message, and path
     * - The error message includes the missing ID
     * This ensures the API provides clear, consistent error details for missing resources.
     */
    @Test
    void testHandleResourceNotFound() {
        // Arrange: Set up the scenario where a book is not found
        // Create the global exception handler instance
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        // Simulate the exception thrown when a book with ID 123 is missing
        String errorMsg = "Book not found with id: 123";
        ResourceNotFoundException ex = new ResourceNotFoundException("123");
        // Create a mock HTTP request to simulate the endpoint that was called
        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/api/books/123");
        // Wrap the mock request in a WebRequest, as expected by the handler
        WebRequest webRequest = new ServletWebRequest(servletRequest);

        // Act
        ResponseEntity<ErrorResponse> response = handler.handleResourceNotFound(ex, webRequest);
        ErrorResponse body = response.getBody();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(body);
        assertEquals(404, body.getStatus());
        assertEquals("Not Found", body.getError());
        assertTrue(body.getMessage().contains("123"));
        assertEquals("/api/books/123", body.getPath());
        assertNotNull(body.getTimestamp());
    }
}
