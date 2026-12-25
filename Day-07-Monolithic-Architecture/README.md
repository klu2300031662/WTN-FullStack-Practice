\# Day 07 – Introduction to Microservices and Monolithic Architecture



\## Project Overview



This project implements a monolithic Student Management application containing Student, Course, Department and Marks modules. All modules operate within a single Spring Boot application and share a common MySQL database.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Data JPA

5\. MySQL

6\. Postman

7\. Swagger UI

8\. JUnit and Mockito



\## Modules Implemented



| Module | Functionality |

|---|---|

| Student | Student registration, retrieval, update and deletion |

| Course | Course creation and retrieval |

| Department | Department creation and retrieval |

| Marks | Course-wise marks management |



\## Features Implemented



\- Monolithic application architecture

\- Layered architecture using Controller, Service and Repository

\- Student, Course, Department and Marks modules

\- Course-wise marks management

\- Inter-module dependency validation

\- REST API validation and exception handling

\- Swagger API documentation

\- Shared MySQL database



\## Marks REST API Endpoints



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /marks | Add student marks |

| GET | /marks | Retrieve all marks |

| GET | /marks/{id} | Retrieve marks by ID |

| GET | /marks/student/{studentId} | Retrieve marks by student |

| GET | /marks/course/{courseId} | Retrieve marks by course |

| PUT | /marks/{id} | Update marks |

| DELETE | /marks/{id} | Delete marks |



\## Module Dependencies



| Module | Depends On | Purpose |

|---|---|---|

| Student | Department | Department association |

| Student | Course | Course enrollment |

| Marks | Student | Student existence validation |

| Marks | Course | Course existence validation |



\## Monolithic Architecture



```mermaid

flowchart TD

&#x20;   A\[Postman / Swagger UI] --> B

&#x20;   subgraph B\[Spring Boot Application - Port 8585]

&#x20;       S\[Student Module]

&#x20;       C\[Course Module]

&#x20;       D\[Department Module]

&#x20;       M\[Marks Module]

&#x20;       S --> D

&#x20;       S --> C

&#x20;       M --> S

&#x20;       M --> C

&#x20;       S --> R\[Repository Layer]

&#x20;       C --> R

&#x20;       D --> R

&#x20;       M --> R

&#x20;   end

&#x20;   R --> DB\[(MySQL - studentdb)]

```



\## Monolithic vs Microservices Architecture



| Feature | Monolithic | Microservices |

|---|---|---|

| Application | Single application | Independent services |

| Deployment | Entire application | Individual services |

| Database | Shared database | Independently managed databases |

| Communication | Internal method calls | REST APIs or messaging |

| Scalability | Entire application | Individual services |

| Fault Isolation | Limited | Improved with appropriate design |

| Complexity | Lower initially | Higher |



\## Concepts Learned



\- Monolithic architecture

\- Microservices architecture

\- Modular application development

\- Inter-module dependencies

\- Separation of concerns

\- Layered architecture

\- Independent service deployment

\- Shared database architecture



\## Application URLs



Base URL: http://localhost:8585



Swagger UI: http://localhost:8585/swagger-ui.html



\## Note



This project extends the Day 06 Student Management application by introducing a separate Marks module and service layers for Course and Department modules. All four modules are deployed as a single application. This implementation serves as the foundation for converting the monolithic application into independent microservices in Day 08.

