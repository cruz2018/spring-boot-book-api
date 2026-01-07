# Unit Tests Folder

This folder contains unit tests for the Book API backend.

## What is a Unit Test?
A unit test checks a single class or method in isolation, using mocks for dependencies. It ensures that each component works as expected on its own.

## What Will Be Tested?
- Service logic (e.g., BookService methods)
- Exception handling (e.g., ResourceNotFoundException)
- Validation logic
- Utility/helper classes

## Not Included
- Integration tests (use QA/integration)
- End-to-end/API tests (use QA/test-cases)

Organize your test files by feature or class for clarity. Example:
- BookServiceTest.java
- BookControllerTest.java
- GlobalExceptionHandlerTest.java

Add more subfolders if needed for large projects.