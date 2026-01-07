package com.example.bookapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import java.util.Collection;

/**
 * REST Controller for Book API.
 * Handles all HTTP requests for /api/books endpoints.
 */
@RestController                    // Tells Spring: "This is a REST API controller"
@RequestMapping("/api/books")      // Base URL for all endpoints: http://localhost:8080/api/books
public class BookController {
    
    // Dependency: BookService handles business logic
    private final BookService bookService;

    /**
     * Constructor injection - Spring automatically provides BookService
     * @param bookService - The service layer that contains business logic
     */
    @Autowired                     // Tells Spring: "Inject BookService here"
    public BookController(BookService bookService) {
        this.bookService = bookService;  // Store the service for use in methods
    }

    // ================================================================
    // ENDPOINT #1: GET /api/books - Get all books
    // ================================================================
    /**
     * Returns all books in the system.
     * URL: GET http://localhost:8080/api/books
     * Response: JSON array of books
     */
    @GetMapping                    // Maps to: GET /api/books
    public Collection<Book> getAllBooks() {
        // Call service layer to get all books from storage (HashMap)
        return bookService.getAllBooks();
        // Spring automatically converts Collection<Book> to JSON
    }

    // ================================================================
    // ENDPOINT #2: GET /api/books/{id} - Get one book by ID
    // ================================================================
    /**
     * Returns a single book by ID.
     * URL: GET http://localhost:8080/api/books/1
     * @param id - Book ID from URL path (e.g., /api/books/1 → id=1)
     * @return Book object (200 OK) or throws ResourceNotFoundException (404 Not Found)
     *
     * Now uses exception-based flow: if not found, exception is thrown and handled globally.
     */
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // ================================================================
    // ENDPOINT #3: POST /api/books - Create a new book
    // ================================================================
    /**
     * Creates a new book.
     * URL: POST http://localhost:8080/api/books
     * Request Body: JSON with title, author, genre
     * @param book - Book object from JSON request body
     * @return Created book with generated ID
     */
    @PostMapping                   // Maps to: POST /api/books
    public Book createBook(@Valid @RequestBody Book book) {
        // @RequestBody: Convert JSON from HTTP body to Book object
        // Example JSON: {"title":"1984","author":"Orwell","genre":"Fiction"}
        
        // @Valid: Trigger validation (@NotBlank, @Size annotations in Book.java)
        // If validation fails → 400 Bad Request automatically
        
        // Call service to create book (generates ID, stores in HashMap)
        return bookService.createBook(book);
        // Returns: Book with ID set (e.g., {"id":1,"title":"1984",...})
        // Spring converts Book to JSON automatically
    }

    // ================================================================
    // ENDPOINT #4: PUT /api/books/{id} - Update existing book
    // ================================================================
    /**
     * Updates an existing book.
     * URL: PUT http://localhost:8080/api/books/1
     * Request Body: JSON with updated fields
     * @param id - Book ID from URL path
     * @param book - Updated book data from JSON request body
     * @return ResponseEntity with updated Book (200 OK) or 404 Not Found
     */
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // ================================================================
    // ENDPOINT #5: DELETE /api/books/{id} - Delete a book
    // ================================================================
    /**
     * Deletes a book by ID.
     * URL: DELETE http://localhost:8080/api/books/1
     * @param id - Book ID from URL path
     * @return ResponseEntity: 204 No Content (deleted) or 404 Not Found
     */
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
}
