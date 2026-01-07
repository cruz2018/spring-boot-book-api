
package com.example.bookapi.unit.model.book;

import com.example.bookapi.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.ConstraintViolation;
import java.util.Set;

/**
 * Unit tests for the Book model/entity.
 *
 * This class covers:
 * - All constructors, getters, and setters
 * - Validation annotations (e.g., @NotBlank, @Size)
 * - equals, hashCode, and toString (if Lombok @Data is used)
 *
 * Each test is documented for clarity and maintainability.
 */
public class BookTest {
    // Print a summary after each test for better output
    @org.junit.jupiter.api.AfterEach
    void afterEachTest(org.junit.jupiter.api.TestInfo testInfo) {
        System.out.println(">>> FINISHED: " + testInfo.getDisplayName() + " <<<\n");
    }

    /**
     * Test that all getters and setters work as expected.
     * This ensures that the Lombok-generated methods are present and functional.
     */
    @Test
    @DisplayName("Should set and get all properties")
    void testGettersAndSetters() {
        // Create a new Book object using the no-args constructor
        Book book = new Book();
        // Set each property using the setter
        book.setId(42L);
        book.setTitle("Test Title");
        book.setAuthor("Test Author");
        book.setGenre("Test Genre");
        // Assert that each getter returns the value that was set
        assertThat(book.getId()).isEqualTo(42L);
        assertThat(book.getTitle()).isEqualTo("Test Title");
        assertThat(book.getAuthor()).isEqualTo("Test Author");
        assertThat(book.getGenre()).isEqualTo("Test Genre");
    }

    /**
     * Test the all-arguments constructor.
     * This ensures that the constructor sets all fields correctly.
     */
    @Test
    @DisplayName("Should use all-args constructor")
    void testAllArgsConstructor() {
        // Create a Book object using the all-args constructor
        Book book = new Book(1L, "Title", "Author", "Genre");
        // Assert that all fields are set as expected
        assertThat(book.getId()).isEqualTo(1L);
        assertThat(book.getTitle()).isEqualTo("Title");
        assertThat(book.getAuthor()).isEqualTo("Author");
        assertThat(book.getGenre()).isEqualTo("Genre");
    }

    /**
     * Test validation annotations on the Book fields.
     * This ensures that @NotBlank and @Size constraints are enforced.
     */
    @Test
    @DisplayName("Should validate constraints on fields")
    void testValidationAnnotations() {
        // Set up a JSR-380 (Bean Validation) validator
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        // Create a Book with invalid (blank) fields
        Book invalidBook = new Book(null, "", "", "");
        // Validate the book and collect constraint violations
        Set<ConstraintViolation<Book>> violations = validator.validate(invalidBook);
        // Assert that violations are present (fields are invalid)
        assertThat(violations).isNotEmpty();
        // Create a Book with all valid fields
        Book validBook = new Book(2L, "Valid Title", "Valid Author", "Valid Genre");
        // Validate the book and collect constraint violations
        violations = validator.validate(validBook);
        // Assert that there are no violations (fields are valid)
        assertThat(violations).isEmpty();
    }

    /**
     * Test Lombok-generated equals, hashCode, and toString methods.
     *
     * Why this matters:
     * - equals: Ensures two Book objects with the same field values are considered equal. This is important for comparing objects and for correct behavior in collections like Set or when removing objects from lists.
     * - hashCode: Ensures that equal Book objects have the same hash code, which is required for correct behavior in hash-based collections (e.g., HashSet, HashMap).
     * - toString: Ensures the string representation of a Book object contains its field values, which is useful for logging, debugging, and displaying object information.
     *
     * What this test does:
     * - Creates two identical Book objects and one different Book object.
     * - Asserts that the identical objects are equal and have the same hash code.
     * - Asserts that the different object is not equal to the others.
     * - Asserts that toString() output contains the expected field values.
     */
    @Test
    @DisplayName("Should have working equals, hashCode, toString")
    void testLombokGeneratedMethods() {
        // Create two identical Book objects and one different
        Book book1 = new Book(1L, "A", "B", "C");
        Book book2 = new Book(1L, "A", "B", "C");
        Book book3 = new Book(2L, "X", "Y", "Z");
        // Assert that book1 equals book2 and has the same hash code
        assertThat(book1).isEqualTo(book2);
        assertThat(book1).hasSameHashCodeAs(book2);
        // Assert that book1 does not equal book3
        assertThat(book1).isNotEqualTo(book3);
        // Assert that toString contains all field values
        assertThat(book1.toString()).contains("A").contains("B").contains("C");
    }
}
