package com.example.bookapi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Represents a book entity in the system.
 * 
 * JPA ANNOTATIONS EXPLAINED:
 * @Entity - Tells Spring this class maps to a database table
 * @Table - Specifies the table name in database
 * @Id - Marks this field as the primary key
 * @GeneratedValue - Database auto-generates ID (like AtomicLong before)
 * @Column - Specifies column constraints (nullable, length, etc.)
 */
@Entity  // JPA: This is a database entity
@Table(name = "books")  // JPA: Table name is "books"
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    /**
     * Unique identifier for the book.
     * 
     * @Id - Primary key
     * @GeneratedValue - Database auto-increments: 1, 2, 3...
     * strategy = IDENTITY - Let database handle ID generation
     */
    @Id  // JPA: Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // JPA: Auto-increment
    private Long id;

    /**
     * Title of the book.
     * 
     * @Column - Database column configuration
     * nullable = false - Same as NOT NULL constraint in SQL
     */
    @Column(nullable = false)  // JPA: Cannot be null in database
    @NotBlank(message = "Title is mandatory")
    @Size(max = 255, message = "Title must be less than 255 characters")
    private String title;

    /**
     * Author of the book.
     */
    @Column(nullable = false)  // JPA: Cannot be null in database
    @NotBlank(message = "Author is mandatory")
    @Size(max = 255, message = "Author must be less than 255 characters")
    private String author;

    /**
     * Genre of the book
     */
    @NotBlank(message = "Genre is mandatory")
    @Size(max = 100, message = "Genre must be less than 100 characters")
    private String genre;

}
