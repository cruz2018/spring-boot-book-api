# Book API - Technical Documentation

## Overview
RESTful API for managing a book catalog built with Spring Boot 3.2.0 and Java 17.

## Architecture

### Layered Architecture Pattern
- **Controller Layer**: Handles HTTP requests and responses
- **Service Layer**: Contains business logic and orchestration
- **Model Layer**: Represents data structures

### Components

#### 1. Book (Model/Entity)
- **Package**: `com.example.bookapi`
- **Purpose**: Represents a book entity in the system
- **Fields**:
  - `id` (Long): Unique identifier
  - `title` (String): Book title (mandatory, max 255 chars)
  - `author` (String): Book author (mandatory, max 255 chars)
- **Annotations**:
  - `@Data`: Lombok - auto-generates getters, setters, equals, hashCode, toString
  - `@NoArgsConstructor`: Lombok - generates no-argument constructor
  - `@AllArgsConstructor`: Lombok - generates constructor with all fields
  - `@NotBlank`: Jakarta Validation - ensures field is not null or empty
  - `@Size`: Jakarta Validation - constrains field length

#### 2. BookController (Controller Layer)
- **Package**: `com.example.bookapi`
- **Base URL**: `/api/books`
- **Purpose**: Handles HTTP requests for book operations
- **Dependencies**: Injects `BookService` via constructor
- **Endpoints**:

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| GET | `/api/books` | Retrieve all books | None | List of books |
| GET | `/api/books/{id}` | Retrieve book by ID | None | Book or 404 |
| POST | `/api/books` | Create new book | Book JSON | Created book |
| PUT | `/api/books/{id}` | Update existing book | Book JSON | Updated book or 404 |
| DELETE | `/api/books/{id}` | Delete book | None | 204 or 404 |

- **Validation**: Uses `@Valid` annotation to enforce input validation

#### 3. BookService (Service Layer)
- **Package**: `com.example.bookapi`
- **Purpose**: Contains business logic for book management
- **Storage**: In-memory HashMap (temporary, for demo purposes)
- **Methods**:
  - `getAllBooks()`: Returns all books
  - `getBookById(Long id)`: Returns Optional<Book>
  - `createBook(Book book)`: Assigns ID and stores book
  - `updateBook(Long id, Book book)`: Updates existing book
  - `deleteBook(Long id)`: Removes book, returns boolean

#### 4. GlobalExceptionHandler (Exception Handling)
- **Package**: `com.example.bookapi`
- **Purpose**: Centralized exception handling for all controllers
- **Extends**: `ResponseEntityExceptionHandler`
- **Handles**: `MethodArgumentNotValidException` for validation errors
- **Response Format**: 
  ```json
  {
    "fieldName": "error message",
    "anotherField": "another error message"
  }
  ```

#### 5. BookApiApplication (Main Application)
- **Package**: `com.example.bookapi`
- **Purpose**: Entry point for Spring Boot application
- **Annotation**: `@SpringBootApplication`

## Technology Stack

### Core Technologies
- **Java**: 17
- **Spring Boot**: 3.2.0
- **Maven**: 3.9.12
- **Build Tool**: Maven

### Dependencies
- `spring-boot-starter-web`: REST API support, embedded Tomcat
- `spring-boot-starter-validation`: Bean validation (Jakarta Validation)
- `spring-boot-starter-test`: Testing framework (JUnit 5, Mockito, AssertJ)
- `lombok`: Boilerplate code reduction

### Validation
- **API**: Jakarta Validation API (formerly javax.validation)
- **Implementation**: Hibernate Validator (included with Spring Boot)

## API Request/Response Examples

### Create Book
**Request:**
```http
POST /api/books
Content-Type: application/json

{
  "title": "The Hobbit",
  "author": "J.R.R. Tolkien"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "The Hobbit",
  "author": "J.R.R. Tolkien"
}
```

**Validation Error (400 Bad Request):**
```json
{
  "title": "Title is mandatory",
  "author": "Author is mandatory"
}
```

### Get All Books
**Request:**
```http
GET /api/books
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "title": "The Hobbit",
    "author": "J.R.R. Tolkien"
  }
]
```

### Get Book by ID
**Request:**
```http
GET /api/books/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "The Hobbit",
  "author": "J.R.R. Tolkien"
}
```

**Response (404 Not Found):** Empty body

### Update Book
**Request:**
```http
PUT /api/books/1
Content-Type: application/json

{
  "title": "The Hobbit (Updated)",
  "author": "J.R.R. Tolkien"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "The Hobbit (Updated)",
  "author": "J.R.R. Tolkien"
}
```

### Delete Book
**Request:**
```http
DELETE /api/books/1
```

**Response (204 No Content):** Empty body

## Build and Run

### Prerequisites
- Java 17 or higher
- Maven 3.9.x or higher

### Build
```bash
mvn clean package
```

### Run
```bash
java -jar target/book-api-0.0.1-SNAPSHOT.jar
```

Or with Maven:
```bash
mvn spring-boot:run
```

### Default Configuration
- **Port**: 8080
- **Base URL**: http://localhost:8080

## Project Structure
```
book-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/bookapi/
│   │   │   ├── Book.java
│   │   │   ├── BookApiApplication.java
│   │   │   ├── BookController.java
│   │   │   ├── BookService.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/bookapi/
│           └── BookControllerTest.java
├── pom.xml
└── Dockerfile
```

## Testing

### Unit Tests
- Framework: JUnit 5
- Mocking: Mockito
- Assertions: AssertJ
- Integration Test: `BookControllerTest` - tests full HTTP request/response cycle

### Run Tests
```bash
mvn test
```

## Containerization

### Dockerfile
- Base Image: `openjdk:17-jdk-slim`
- Exposed Port: 8080
- Entry Point: Java JAR execution

### Build Docker Image
```bash
docker build -t book-api:latest .
```

### Run Docker Container
```bash
docker run -p 8080:8080 book-api:latest
```

## Design Patterns & Best Practices

### Applied Patterns
1. **Layered Architecture**: Separation of concerns (Controller, Service, Model)
2. **Dependency Injection**: Constructor-based injection for testability
3. **RESTful Design**: Standard HTTP methods and status codes
4. **DTO Pattern**: Book class serves as both entity and DTO
5. **Exception Handling**: Centralized with @ControllerAdvice

### Best Practices
- Input validation with Jakarta Validation
- Optional for null-safe operations
- Lombok to reduce boilerplate
- Meaningful HTTP status codes
- Clean, readable code structure
- JavaDoc comments for documentation

## Limitations & Future Enhancements

### Current Limitations
- In-memory storage (data lost on restart)
- No persistence layer (database)
- No authentication/authorization
- No pagination for large datasets
- No search/filter capabilities

### Recommended Enhancements
1. Add database persistence (JPA + H2/MySQL/PostgreSQL)
2. Implement Spring Security + JWT authentication
3. Add pagination and sorting
4. Implement search and filtering
5. Add API documentation (Swagger/OpenAPI)
6. Implement logging (SLF4J/Logback)
7. Add metrics and monitoring
8. Implement caching
9. Add more comprehensive tests
10. Deploy to cloud (AWS/Azure/GCP)

## Error Handling

### HTTP Status Codes
- **200 OK**: Successful GET, PUT
- **204 No Content**: Successful DELETE
- **400 Bad Request**: Validation errors
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: Unexpected errors

### Validation Error Format
```json
{
  "field1": "error message 1",
  "field2": "error message 2"
}
```

## Configuration

### application.properties
```properties
server.port=8080
```

## License & Contact
- **Version**: 0.0.1-SNAPSHOT
- **Group ID**: com.example
- **Artifact ID**: book-api
