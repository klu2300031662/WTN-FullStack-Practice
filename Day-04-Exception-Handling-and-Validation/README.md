\# Day 04 – Exception Handling and REST API Validation



\## Project Overview



This project extends the Student Management REST API by implementing custom exceptions, global exception handling and request data validation using Spring Boot.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Data JPA

5\. Hibernate

6\. MySQL

7\. Jakarta Bean Validation

8\. Postman



\## Features Implemented



\- Custom exception handling

\- Global exception handling using @ControllerAdvice

\- Duplicate student detection

\- Student existence verification

\- Student name validation

\- Email format validation

\- Marks range validation

\- Multiple validation error handling

\- Appropriate HTTP status codes and error messages



\## Custom Exceptions



| Exception | Description | HTTP Status |

|---|---|---|

| StudentNotFoundException | Student ID does not exist | 404 Not Found |

| DuplicateStudentException | Student ID already exists | 409 Conflict |

| InvalidMarksException | Marks are outside the valid range | 400 Bad Request |



\## Validation Rules



| Attribute | Validation |

|---|---|

| Student Name | Must not be empty |

| Email | Must not be empty and must have a valid format |

| Marks | Must be between 0 and 100 |



\## REST API Endpoints



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /students | Add a student with validation |

| GET | /students | Retrieve all students |

| GET | /students/{id} | Retrieve student by ID with exception handling |

| PUT | /students/{id} | Update student details with validation |

| DELETE | /students/{id} | Delete student with exception handling |



\## Postman Testing



| Test Case | Expected HTTP Status |

|---|---|

| Student not found | 404 Not Found |

| Duplicate student | 409 Conflict |

| Empty student name | 400 Bad Request |

| Invalid email | 400 Bad Request |

| Invalid marks | 400 Bad Request |

| Multiple validation errors | 400 Bad Request |

| Valid student registration | 200 OK |

| Update nonexistent student | 404 Not Found |

| Delete nonexistent student | 404 Not Found |



\## Concepts Learned



\- Custom exceptions using RuntimeException

\- Centralized exception handling

\- @ControllerAdvice

\- @ExceptionHandler

\- @ResponseStatus

\- @Valid

\- @NotBlank

\- @Email

\- @Min and @Max

\- MethodArgumentNotValidException

\- HTTP status codes

\- Server-side input validation



\## Note



This project is an extension of the Day 03 Student Management application. Previously implemented CRUD operations, pagination, sorting, entity relationships and JPQL queries are retained. REST API validation and exception handling were tested using Postman. The application runs on port 8585.

