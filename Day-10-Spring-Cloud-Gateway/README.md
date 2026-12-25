

\# Day-10 - Spring Cloud Gateway



\## Project Overview



This project implements Spring Cloud Gateway as a centralized entry

point for the Student Management Microservices application.



The API Gateway routes incoming requests to Student Service,

Course Service and Marks Service using Eureka Service Discovery

and Spring Cloud LoadBalancer.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Spring Cloud Gateway

4\. Netflix Eureka

5\. Spring Cloud LoadBalancer

6\. OpenFeign

7\. Spring Data JPA

8\. MySQL

9\. Maven

10\. Postman



\## Microservices Implemented



| Application | Port |

|---|---|

| Eureka Server | 8761 |

| Student Service | 8081 |

| Course Service | 8082 |

| Marks Service | 8083 |

| API Gateway | 8086 |



\## Features Implemented



\- Centralized API Gateway

\- Dynamic service discovery

\- Discovery-based request routing

\- Load-balanced service communication

\- Student CRUD operations through Gateway

\- Course CRUD operations through Gateway

\- Marks CRUD operations through Gateway

\- Service-to-service communication using OpenFeign

\- Direct and Gateway-based API access comparison



\## System Architecture



```mermaid

flowchart TD

&#x20;   A\[Client / Postman] --> B\[API Gateway : 8086]

&#x20;   B --> C\[Student Service : 8081]

&#x20;   B --> D\[Course Service : 8082]

&#x20;   B --> E\[Marks Service : 8083]



&#x20;   B -.-> F\[Eureka Server : 8761]

&#x20;   C -.-> F

&#x20;   D -.-> F

&#x20;   E -.-> F



&#x20;   C --> G\[(studentdb\_ms)]

&#x20;   D --> H\[(coursedb)]

&#x20;   E --> I\[(marksdb)]



&#x20;   E -->|OpenFeign| C

&#x20;   E -->|OpenFeign| D

```



\## Gateway Routing Configuration



| Route | Destination |

|---|---|

| /api/students/\*\* | lb://student-service |

| /api/courses/\*\* | lb://course-service |

| /api/marks/\*\* | lb://marks-service |



The StripPrefix filter removes the /api prefix before

forwarding requests to the respective microservice.



\## API Endpoints



\### Student Service



| Method | Endpoint |

|---|---|

| GET | /api/students |

| GET | /api/students/{id} |

| POST | /api/students |

| PUT | /api/students/{id} |

| DELETE | /api/students/{id} |



\### Course Service



| Method | Endpoint |

|---|---|

| GET | /api/courses |

| GET | /api/courses/{id} |

| POST | /api/courses |

| PUT | /api/courses/{id} |

| DELETE | /api/courses/{id} |



\### Marks Service



| Method | Endpoint |

|---|---|

| GET | /api/marks |

| GET | /api/marks/{id} |

| POST | /api/marks |

| PUT | /api/marks/{id} |

| DELETE | /api/marks/{id} |

| GET | /api/marks/details/{id} |



\## Direct Access vs Gateway Access



| Direct Service Access | Gateway Access |

|---|---|

| localhost:8081/students | localhost:8086/api/students |

| localhost:8082/courses | localhost:8086/api/courses |

| localhost:8083/marks | localhost:8086/api/marks |



\## Database Configuration



```sql

CREATE DATABASE IF NOT EXISTS studentdb\_ms;

CREATE DATABASE IF NOT EXISTS coursedb;

CREATE DATABASE IF NOT EXISTS marksdb;

```



Configure the DB\_PASSWORD environment variable before

starting the database-dependent microservices.



\## Execution Procedure



1\. Start MySQL Server.

2\. Start Eureka Server.

3\. Start Student Service.

4\. Start Course Service.

5\. Start Marks Service.

6\. Start API Gateway.

7\. Verify service registration in the Eureka dashboard.

8\. Execute Gateway endpoints using Postman.

9\. Verify discovery-based routing.

10\. Compare direct service access with Gateway access.



\## Troubleshooting



The API Gateway initially failed to start because ports

8080 and 8085 were already occupied.



Port availability was checked using the Windows netstat

command, and the Gateway was configured to use port 8086.



\## Concepts Learned



\- Spring Cloud Gateway

\- Centralized request routing

\- Route predicates and filters

\- Eureka-based service discovery

\- Load-balanced routing

\- Reactive Gateway architecture

\- Microservices integration

\- Port conflict identification and resolution



\## Note



This project is developed as part of the Wipro TalentNext

Full Stack Development Hands-on Practice.



