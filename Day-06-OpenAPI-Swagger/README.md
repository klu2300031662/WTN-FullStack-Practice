\# Day 06 – API Documentation using OpenAPI and Swagger



\## Project Overview



This project extends the Student Management application by integrating Springdoc OpenAPI and Swagger UI to provide interactive REST API documentation and testing.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Data JPA

5\. MySQL

6\. Springdoc OpenAPI

7\. Swagger UI

8\. JUnit and Mockito



\## Features Implemented



\- Springdoc OpenAPI integration

\- Interactive Swagger UI

\- Custom API documentation configuration

\- REST API descriptions

\- Request parameter documentation

\- HTTP response code documentation

\- Student entity schema documentation

\- API grouping using tags

\- Interactive CRUD operations

\- Pagination, sorting and filtering API documentation



\## REST API Endpoints



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /students | Register a student |

| GET | /students | Retrieve all students |

| GET | /students/{id} | Retrieve student by ID |

| PUT | /students/{id} | Update student details |

| DELETE | /students/{id} | Delete a student |

| GET | /students/page | Retrieve paginated students |

| GET | /students/sort/name | Sort students by name |

| GET | /students/sort/marks | Sort students by marks |

| GET | /students/department/{department} | Filter students by department |

| GET | /students/name/{name} | Search students by name |

| GET | /students/marks/{marks} | Filter students by marks |

| POST | /departments | Create a department |

| GET | /departments | Retrieve departments |

| POST | /courses | Create a course |

| GET | /courses | Retrieve courses |



\## Swagger Annotations



| Annotation | Purpose |

|---|---|

| @Tag | Groups related APIs |

| @Operation | Provides API summaries and descriptions |

| @Parameter | Documents request parameters |

| @ApiResponse | Documents HTTP response codes |

| @ApiResponses | Groups multiple response codes |

| @Schema | Documents entity attributes |



\## HTTP Response Codes



| Status Code | Description |

|---|---|

| 200 OK | Successful operation |

| 400 Bad Request | Invalid request data |

| 404 Not Found | Student does not exist |

| 409 Conflict | Duplicate student ID |



\## API Documentation URLs



Swagger UI:



http://localhost:8585/swagger-ui.html



OpenAPI JSON:



http://localhost:8585/v3/api-docs



\## Concepts Learned



\- OpenAPI specification

\- Springdoc OpenAPI integration

\- Swagger UI configuration

\- REST API documentation

\- Request and response schemas

\- API descriptions and parameters

\- HTTP response code documentation

\- Interactive API testing



\## Note



This project is an extension of the Day 05 Student Management application. Previously implemented CRUD operations, database connectivity, entity relationships, JPQL queries, exception handling, validation and automated tests are retained. Swagger UI provides an interactive interface for exploring and executing REST APIs.

