# JIRA Ticket: Increase Book.java Unit Test Coverage

**Type:** Task
**Status:** To Do
**Priority:** Medium
**Sprint:** [Add your current sprint name here]

## Summary
Increase unit test coverage for the Book entity/model class to improve code quality and maintainability.

## Description
Currently, the Book.java class has less than 50% code coverage, mainly due to untested getters, setters, constructors, and validation annotations. This task is to:
- Add a dedicated BookTest.java in `src/test/java/com/example/bookapi/unit/model/book/`.
- Cover all constructors, getters, setters, and validation annotations.
- Test Lombok-generated methods (equals, hashCode, toString).
- Ensure JaCoCo coverage for Book.java is above 90%.

## Acceptance Criteria
- [ ] BookTest.java exists and is committed to the repository.
- [ ] All fields and methods in Book.java are covered by unit tests.
- [ ] JaCoCo report shows >90% coverage for Book.java.
- [ ] Tests pass in CI/CD pipeline.

## Notes
- See recent coverage report for current gaps.
- Coordinate with QA for any edge-case validation scenarios.

---
*Created automatically by GitHub Copilot for sprint planning.*
