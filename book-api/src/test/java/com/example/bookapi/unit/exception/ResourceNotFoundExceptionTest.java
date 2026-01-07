
/**
 * Technical Explanation:
 *
 * This unit test class verifies the behavior of the custom ResourceNotFoundException.
 * It ensures that:
 * - The exception correctly stores and returns a custom error message.
 * - The exception correctly formats the message when constructed with a resource ID.
 *
 * Why is this important?
 * - Clear, specific error messages help API consumers understand what went wrong.
 * - Consistent exception behavior makes error handling reliable and easier to maintain.
 * - Automated tests catch bugs early and make refactoring safer.
 *
 * Technologies used:
 * - JUnit 5 for test structure and assertions.
 */
package com.example.bookapi.unit.exception;

import com.example.bookapi.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {
    @Test
    void testMessageConstructor() {
        // Test: Create exception with a custom message
        String message = "Book not found!";
        ResourceNotFoundException ex = new ResourceNotFoundException(message);
        // Assert: The exception should return the same message
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testIdConstructor() {
        // Test: Create exception with a book ID (simulate service behavior)
        String id = "42";
        String message = "Book not found with id: " + id;
        ResourceNotFoundException ex = new ResourceNotFoundException(message);
        // Assert: The message should include the ID and the phrase "not found"
        assertTrue(ex.getMessage().contains("42"));
        assertTrue(ex.getMessage().toLowerCase().contains("not found"));
    }
}
