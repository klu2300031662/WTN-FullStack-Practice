\# Day 08 – Convert Monolith into Microservices



\## Project Overview



This project converts the monolithic Student Management application developed in Day 07 into three independent Spring Boot microservices. Each microservice runs on a separate port, maintains its own database schema and provides independent REST APIs.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Web

5\. Spring Data JPA

6\. Jakarta Validation

7\. MySQL

8\. Postman



\## Microservices Implemented



| Microservice | Port | Database |

|---|---|---|

| Student Service | 8081 | studentdb\_ms |

| Course Service | 8082 | coursedb |

| Marks Service | 8083 | marksdb |



\## Features Implemented



\- Conversion of monolithic architecture into microservices

\- Independent Spring Boot applications

\- Separate database schemas

\- Controller, Service and Repository layers

\- Independent CRUD operations

\- Request data validation

\- HTTP exception handling

\- Student filtering and searching

\- Course filtering

\- Course-wise student marks management

\- Independent service execution



\## Microservices Architecture



```mermaid

flowchart TD

&#x20;   P\[Postman Client]

&#x20;   P --> S\[Student Service - 8081]

&#x20;   P --> C\[Course Service - 8082]

&#x20;   P --> M\[Marks Service - 8083]

&#x20;   S --> SD\[(studentdb\_ms)]

&#x20;   C --> CD\[(coursedb)]

&#x20;   M --> MD\[(marksdb)]

```



\## Student Service REST API Endpoints



Base URL: http://localhost:8081



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /students | Register student |

| GET | /students | Retrieve all students |

| GET | /students/{id} | Retrieve student by ID |

| PUT | /students/{id} | Update student |

| DELETE | /students/{id} | Delete student |

| GET | /students/department/{department} | Filter by department |

| GET | /students/name/{name} | Search by student name |

| GET | /students/marks/{marks} | Filter by minimum marks |



\## Course Service REST API Endpoints



Base URL: http://localhost:8082



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /courses | Create course |

| GET | /courses | Retrieve all courses |

| GET | /courses/{id} | Retrieve course by ID |

| PUT | /courses/{id} | Update course |

| DELETE | /courses/{id} | Delete course |

| GET | /courses/department/{department} | Filter by department |



\## Marks Service REST API Endpoints



Base URL: http://localhost:8083



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /marks | Add student marks |

| GET | /marks | Retrieve all marks |

| GET | /marks/{id} | Retrieve marks by ID |

| GET | /marks/student/{studentId} | Retrieve marks by student |

| GET | /marks/course/{courseId} | Retrieve marks by course |

| PUT | /marks/{id} | Update marks |

| DELETE | /marks/{id} | Delete marks |



\## Database Configuration



```sql

CREATE DATABASE IF NOT EXISTS studentdb\_ms;

CREATE DATABASE IF NOT EXISTS coursedb;

CREATE DATABASE IF NOT EXISTS marksdb;

```



Each microservice maintains its own database schema. Tables are automatically generated using Hibernate.



The database password is configured through the DB\_PASSWORD environment variable.



\## Independent Service Execution



Each microservice can be started and stopped independently. Student Service and Marks Service can continue handling their existing independent API operations when Course Service is stopped.



\## Execution Procedure



1\. Create the three MySQL database schemas.

2\. Configure the DB\_PASSWORD environment variable.

3\. Import the three Maven projects into Spring Tool Suite.

4\. Run each project as a Spring Boot application.

5\. Test the REST API endpoints using Postman.



\## Concepts Learned



\- Microservices architecture

\- Monolithic application decomposition

\- Database per service pattern

\- Loose coupling

\- Separation of concerns

\- Independent service deployment

\- REST API development

\- Independent service execution

\- Fault isolation



\## Note



This project represents the initial conversion of the monolithic Student Management application into independent microservices. Service discovery, inter-service communication, API Gateway and fault tolerance will be introduced in subsequent hands-on exercises. Marks Service currently stores student and course IDs without validating their existence through other services.

