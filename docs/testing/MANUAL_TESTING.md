# Manual Testing Documentation - Book API

## Overview
This document contains manual test cases for the Book API. These tests should be executed using Postman or similar API testing tools.

---

## Test Environment
- **Base URL**: `http://localhost:8080`
- **API Endpoint**: `/api/books`
- **Tool**: Postman

---

## Test Cases

### TC-001: Create Book - Success
**Objective**: Verify that a book can be created successfully with all required fields

**Pre-conditions**: Application is running on port 8080

**Test Steps**:
1. Open Postman
2. Set Method: `POST`
3. Set URL: `http://localhost:8080/api/books`
4. Set Headers:
   - `Content-Type: application/json`
5. Set Body (raw JSON):
```json
{
  "title": "1984",
  "author": "George Orwell",
  "genre": "Dystopian Fiction"
}
```
6. Click Send

**Expected Result**:
- Status Code: `200 OK`
- Response Body contains:
  - `id`: (auto-generated number)
  - `title`: "1984"
  - `author`: "George Orwell"
  - `genre`: "Dystopian Fiction"

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

**Notes**:

---

### TC-002: Get All Books - Empty List
**Objective**: Verify that GET all books returns empty array when no books exist

**Pre-conditions**: Fresh application start (no books created)

**Test Steps**:
1. Set Method: `GET`
2. Set URL: `http://localhost:8080/api/books`
3. Click Send

**Expected Result**:
- Status Code: `200 OK`
- Response Body: `[]` (empty array)

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-003: Get All Books - With Data
**Objective**: Verify that GET all books returns array of created books

**Pre-conditions**: At least one book created (run TC-001 first)

**Test Steps**:
1. Set Method: `GET`
2. Set URL: `http://localhost:8080/api/books`
3. Click Send

**Expected Result**:
- Status Code: `200 OK`
- Response Body: Array with book objects
- Each book has: `id`, `title`, `author`, `genre`

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-004: Get Book by ID - Success
**Objective**: Verify that a specific book can be retrieved by its ID

**Pre-conditions**: Book with ID exists (note ID from TC-001)

**Test Steps**:
1. Set Method: `GET`
2. Set URL: `http://localhost:8080/api/books/{id}` (replace {id} with actual ID)
3. Click Send

**Expected Result**:
- Status Code: `200 OK`
- Response Body: Book object with matching ID

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-005: Get Book by ID - Not Found
**Objective**: Verify that 404 is returned when book ID doesn't exist

**Pre-conditions**: None

**Test Steps**:
1. Set Method: `GET`
2. Set URL: `http://localhost:8080/api/books/999`
3. Click Send

**Expected Result**:
- Status Code: `404 Not Found`

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-006: Update Book - Success
**Objective**: Verify that an existing book can be updated

**Pre-conditions**: Book with ID exists

**Test Steps**:
1. Set Method: `PUT`
2. Set URL: `http://localhost:8080/api/books/{id}`
3. Set Headers: `Content-Type: application/json`
4. Set Body:
```json
{
  "title": "1984 (Updated Edition)",
  "author": "George Orwell",
  "genre": "Dystopian Fiction"
}
```
5. Click Send

**Expected Result**:
- Status Code: `200 OK`
- Response Body: Updated book with new title

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-007: Delete Book - Success
**Objective**: Verify that a book can be deleted

**Pre-conditions**: Book with ID exists

**Test Steps**:
1. Set Method: `DELETE`
2. Set URL: `http://localhost:8080/api/books/{id}`
3. Click Send
4. Verify deletion with GET request

**Expected Result**:
- Status Code: `204 No Content`
- Subsequent GET returns `404 Not Found`

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-008: Create Book - Missing Title (Validation)
**Objective**: Verify validation error when title is missing

**Pre-conditions**: None

**Test Steps**:
1. Set Method: `POST`
2. Set URL: `http://localhost:8080/api/books`
3. Set Headers: `Content-Type: application/json`
4. Set Body:
```json
{
  "author": "George Orwell",
  "genre": "Dystopian Fiction"
}
```
5. Click Send

**Expected Result**:
- Status Code: `400 Bad Request`
- Error message mentions "Title is mandatory"

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-009: Create Book - Missing Genre (Validation)
**Objective**: Verify validation error when genre is missing

**Pre-conditions**: None

**Test Steps**:
1. Set Method: `POST`
2. Set URL: `http://localhost:8080/api/books`
3. Set Headers: `Content-Type: application/json`
4. Set Body:
```json
{
  "title": "1984",
  "author": "George Orwell"
}
```
5. Click Send

**Expected Result**:
- Status Code: `400 Bad Request`
- Error message mentions "Gender is mandatory" (or Genre)

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

### TC-010: Create Book - Genre Too Long (Validation)
**Objective**: Verify validation error when genre exceeds 100 characters

**Pre-conditions**: None

**Test Steps**:
1. Set Method: `POST`
2. Set URL: `http://localhost:8080/api/books`
3. Set Headers: `Content-Type: application/json`
4. Set Body:
```json
{
  "title": "Test Book",
  "author": "Test Author",
  "genre": "A very long genre name that exceeds one hundred characters to test the validation maximum length constraint properly"
}
```
5. Click Send

**Expected Result**:
- Status Code: `400 Bad Request`
- Error message mentions genre size limit

**Actual Result**: [To be filled during test execution]

**Status**: [ ] Pass [ ] Fail

---

## Test Execution Summary

**Date**: _________________  
**Tester**: _________________  
**Application Version**: 0.0.1-SNAPSHOT  

| Test Case | Status | Notes |
|-----------|--------|-------|
| TC-001 | [ ] Pass [ ] Fail | |
| TC-002 | [ ] Pass [ ] Fail | |
| TC-003 | [ ] Pass [ ] Fail | |
| TC-004 | [ ] Pass [ ] Fail | |
| TC-005 | [ ] Pass [ ] Fail | |
| TC-006 | [ ] Pass [ ] Fail | |
| TC-007 | [ ] Pass [ ] Fail | |
| TC-008 | [ ] Pass [ ] Fail | |
| TC-009 | [ ] Pass [ ] Fail | |
| TC-010 | [ ] Pass [ ] Fail | |

**Overall Result**: _____ / 10 tests passed

---

## Known Issues
- [Document any bugs or issues found during testing]

---

## Notes
- Add any additional observations or comments here
