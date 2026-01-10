# 📚 Spring Boot Book API

A production-ready RESTful API for book management built with Spring Boot, featuring comprehensive unit testing, exception handling, and industry best practices.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Test Coverage](https://img.shields.io/badge/Coverage-83%25-success.svg)](./target/site/jacoco/index.html)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

## 🎯 Project Overview

This project demonstrates professional Java backend development with:
- ✅ **Full CRUD operations** with RESTful endpoints
- ✅ **83% test coverage** with 37 unit & integration tests
- ✅ **Clean architecture** following Spring Boot best practices
- ✅ **Exception handling** with custom error responses
- ✅ **Data validation** using Jakarta Bean Validation
- ✅ **JPA/Hibernate** with H2 in-memory database
- ✅ **Professional documentation** and code comments

**Perfect for:** Learning Spring Boot, portfolio projects, job interviews, and expanding with advanced features.

---

## 🛠️ Technologies Used

| Category | Technology |
|----------|-----------|
| **Language** | Java 17 |
| **Framework** | Spring Boot 3.2.0 |
| **Build Tool** | Maven 3.9+ |
| **Database** | H2 (in-memory) |
| **ORM** | Spring Data JPA + Hibernate |
| **Testing** | JUnit 5, Mockito, AssertJ |
| **Coverage** | JaCoCo |
| **Utilities** | Lombok |

---

## 📋 Prerequisites

Before you begin, ensure you have installed:

- **Java 17** or higher - [Download here](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.9+** - [Download here](https://maven.apache.org/download.cgi)
- **Git** - [Download here](https://git-scm.com/downloads)
- **IDE** (optional but recommended):
  - IntelliJ IDEA Community Edition
  - Eclipse IDE for Java Developers
  - VS Code with Java Extension Pack

### Verify Installation

```bash
java -version   # Should show Java 17+
mvn -version    # Should show Maven 3.9+
git --version   # Should show Git 2.0+
```

---

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/cruz2018/spring-boot-book-api.git
cd spring-boot-book-api
```

### 2. Build the Project

```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the source code
- Run all 37 tests
- Generate test coverage report
- Package the application as a JAR file

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR directly:

```bash
java -jar target/bookapi-0.0.1-SNAPSHOT.jar
```

**Server starts on:** `http://localhost:8080`

### 4. Access H2 Database Console (Optional)

- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:file:./data/bookdb`
- **Username:** `sa`
- **Password:** `password`

---

## 📚 API Endpoints

### Base URL: `http://localhost:8080/api/books`

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| `GET` | `/api/books` | Get all books | 200 OK |
| `GET` | `/api/books/{id}` | Get book by ID | 200 OK, 404 Not Found |
| `POST` | `/api/books` | Create new book | 201 Created, 400 Bad Request |
| `PUT` | `/api/books/{id}` | Update book | 200 OK, 404 Not Found |
| `DELETE` | `/api/books/{id}` | Delete book | 204 No Content, 404 Not Found |

### Example Requests

#### Create a Book (POST)
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publishedYear": 2018
  }'
```

#### Get All Books (GET)
```bash
curl http://localhost:8080/api/books
```

#### Get Book by ID (GET)
```bash
curl http://localhost:8080/api/books/1
```

#### Update a Book (PUT)
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java - Third Edition",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publishedYear": 2018
  }'
```

#### Delete a Book (DELETE)
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

### Sample Response (Success)
```json
{
  "id": 1,
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "978-0134685991",
  "publishedYear": 2018
}
```

### Sample Error Response
```json
{
  "timestamp": "2026-01-07T10:30:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 999",
  "path": "/api/books/999"
}
```

---

## 🧪 Running Tests

### Run All Tests
```bash
mvn test
```

### Run Tests with Coverage Report
```bash
mvn clean test jacoco:report
```

**View coverage report:** Open `target/site/jacoco/index.html` in your browser.

### Test Statistics
- **Total Tests:** 37
- **Unit Tests:** 34
- **Integration Tests:** 3
- **Test Coverage:** 83%
- **Execution Time:** < 2 seconds

### Test Structure
```
src/test/java/
├── integration/
│   └── BookControllerIntegrationTest.java (3 tests)
└── unit/
    ├── model/
    │   └── BookTest.java (4 tests)
    ├── service/
    │   ├── create/BookServiceCreateTest.java (2 tests)
    │   ├── read/BookServiceGetAllBooksTest.java (2 tests)
    │   ├── read/BookServiceGetBookByIdTest.java (2 tests)
    │   ├── update/BookServiceUpdateTest.java (2 tests)
    │   └── delete/BookServiceDeleteTest.java (2 tests)
    └── exception/
        ├── ErrorResponseTest.java (4 tests)
        ├── ResourceNotFoundExceptionTest.java (2 tests)
        └── GlobalExceptionHandlerTest.java (1 test)
```

---

## 📁 Project Structure

```
book-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/bookapi/
│   │   │   ├── Book.java                      # Entity/Model
│   │   │   ├── BookRepository.java             # Data Access Layer
│   │   │   ├── BookService.java                # Business Logic Layer
│   │   │   ├── BookController.java             # REST API Layer
│   │   │   ├── GlobalExceptionHandler.java     # Exception Handling
│   │   │   ├── dto/
│   │   │   │   └── ErrorResponse.java          # Error DTO
│   │   │   └── exception/
│   │   │       └── ResourceNotFoundException.java
│   │   └── resources/
│   │       └── application.properties          # Configuration
│   └── test/
│       ├── java/com/example/bookapi/
│       │   ├── integration/                    # Integration Tests
│       │   └── unit/                           # Unit Tests
│       └── resources/
│           └── test-data/                      # Test JSON files
├── docs/                                       # Learning Documentation
│   ├── learning/                               # Core Concepts
│   │   ├── 01-jpa-entity-mapping.md
│   │   ├── 02-repository-pattern.md
│   │   ├── 03-persistence-vs-in-memory.md
│   │   └── 04-h2-database-configuration.md
│   ├── backend-tasks/                          # Feature Implementation
│   ├── user-stories/                           # Requirements
│   └── testing/                                # Testing Strategy
├── QA/                                         # Quality Assurance
│   ├── test-cases/                             # Manual Test Cases
│   └── BookAPI-Postman-Collection.json         # Postman Tests
├── scripts/                                    # PowerShell Scripts
├── pom.xml                                     # Maven Configuration
└── README.md                                   # This file
```

---

## 🏗️ Architecture & Best Practices

This project follows industry-standard practices:

### 1. **Layered Architecture**
```
Controller (REST API) 
    ↓
Service (Business Logic)
    ↓
Repository (Data Access)
    ↓
Database (H2)
```

### 2. **Dependency Injection**
- Uses `@Autowired` and constructor injection
- Promotes loose coupling and testability

### 3. **Exception Handling**
- Global exception handler with `@ControllerAdvice`
- Custom exceptions (`ResourceNotFoundException`)
- Standardized error responses

### 4. **Validation**
- Bean Validation with annotations (`@NotBlank`, `@Size`)
- Automatic validation in controllers

### 5. **Testing Strategy**
- **Unit Tests:** Test individual components in isolation using Mockito
- **Integration Tests:** Test full HTTP request/response cycle
- **Test Coverage:** Aim for >80% code coverage

### 6. **Code Quality**
- Lombok to reduce boilerplate code
- Clear naming conventions
- Comprehensive JavaDoc comments
- Separation of concerns

### 7. **RESTful Design**
- Proper HTTP methods (GET, POST, PUT, DELETE)
- Correct status codes (200, 201, 204, 404)
- Resource-based URLs
- JSON request/response format

---

## 📖 Learning Resources

Explore the `/docs/learning/` folder for detailed explanations:

1. **[JPA Entity Mapping](docs/learning/01-jpa-entity-mapping.md)**
   - `@Entity`, `@Id`, `@GeneratedValue`
   - Table and column mapping
   - JPA lifecycle

2. **[Repository Pattern](docs/learning/02-repository-pattern.md)**
   - Spring Data JPA
   - Built-in CRUD methods
   - Custom queries

3. **[Persistence vs In-Memory](docs/learning/03-persistence-vs-in-memory.md)**
   - Database configuration
   - H2 modes (in-memory vs file-based)
   - Production considerations

4. **[H2 Database Configuration](docs/learning/04-h2-database-configuration.md)**
   - Connection settings
   - Console access
   - Data persistence

---

## 🎓 What You'll Learn

By studying this project, you'll understand:

- ✅ Spring Boot application structure
- ✅ RESTful API design principles
- ✅ JPA entity mapping and relationships
- ✅ Repository pattern with Spring Data
- ✅ Service layer business logic
- ✅ Controller layer with REST endpoints
- ✅ Exception handling strategies
- ✅ Bean validation techniques
- ✅ Unit testing with JUnit 5 & Mockito
- ✅ Integration testing with Spring Boot Test
- ✅ Test coverage analysis with JaCoCo
- ✅ Maven project management
- ✅ Git version control workflow

---

## 🚀 Next Steps & Enhancements

Ready to expand? Try adding these features:

### Beginner Level
- [ ] Add pagination and sorting to GET /api/books
- [ ] Implement search/filter by title or author
- [ ] Add Swagger/OpenAPI documentation
- [ ] Create a simple frontend (HTML/JS or React)

### Intermediate Level
- [ ] Add authentication with Spring Security
- [ ] Implement JWT token-based authorization
- [ ] Add book categories/genres
- [ ] Implement soft delete functionality
- [ ] Add audit fields (createdAt, updatedAt)

### Advanced Level
- [ ] Migrate to PostgreSQL/MySQL
- [ ] Add Redis caching
- [ ] Implement rate limiting
- [ ] Add Docker support
- [ ] Set up CI/CD pipeline
- [ ] Deploy to AWS/Heroku

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👤 Author

**Marcus Vinicius Ferreira Cruz**

- GitHub: [@cruz2018](https://github.com/cruz2018)
- LinkedIn: [Add your LinkedIn](https://linkedin.com/in/yourprofile)
- Email: mvferreira@knowmadmood.com

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- Baeldung Spring Tutorials
- Java community resources
- Test-Driven Development principles

---

## 📞 Support

If you have questions or need help:

1. Check the [/docs](docs/) folder for detailed guides
2. Review existing [Issues](https://github.com/cruz2018/spring-boot-book-api/issues)
3. Create a new issue with your question
4. Contact via email for urgent matters

---

**⭐ If you found this project helpful, please give it a star!**

**🔗 Share with others learning Spring Boot!**
