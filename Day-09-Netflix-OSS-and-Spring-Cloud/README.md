\# Day 09 – Netflix OSS and Spring Cloud



\## Project Overview



This project extends the independent microservices developed in Day 08 by integrating Netflix Eureka, Spring Cloud OpenFeign and Spring Cloud LoadBalancer. The microservices register themselves with the Eureka Discovery Server and communicate using registered service names instead of hardcoded URLs.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Cloud

5\. Netflix Eureka Server

6\. Netflix Eureka Client

7\. Spring Cloud OpenFeign

8\. Spring Cloud LoadBalancer

9\. Spring Data JPA

10\. MySQL

11\. Postman



\## Microservices Configuration



| Application | Port | Database |

|---|---|---|

| Eureka Server | 8761 | Not Required |

| Student Service | 8081 | studentdb\_ms |

| Course Service | 8082 | coursedb |

| Marks Service | 8083 | marksdb |

| Course Service Instance 2 | 8084 | coursedb |



\## Features Implemented



\- Eureka Discovery Server

\- Automatic microservice registration

\- Dynamic service discovery

\- Eureka Dashboard

\- OpenFeign client interfaces

\- Inter-service REST communication

\- Data Transfer Objects

\- Student and course existence validation

\- Combined student, course and marks information

\- Client-side load balancing

\- Multiple instances of Course Service

\- Basic remote service exception handling



\## Microservices Architecture



```mermaid

flowchart TD

&#x20;   E\[Eureka Server - 8761]

&#x20;   S\[Student Service - 8081]

&#x20;   C\[Course Service - 8082]

&#x20;   C2\[Course Service - 8084]

&#x20;   M\[Marks Service - 8083]

&#x20;   P\[Postman Client]

&#x20;   L\[Spring Cloud LoadBalancer]



&#x20;   S -. Registration .-> E

&#x20;   C -. Registration .-> E

&#x20;   C2 -. Registration .-> E

&#x20;   M -. Registration .-> E



&#x20;   P --> M

&#x20;   M -->|OpenFeign| L

&#x20;   L -. Service Discovery .-> E

&#x20;   L --> S

&#x20;   L --> C

&#x20;   L --> C2



&#x20;   S --> SD\[(studentdb\_ms)]

&#x20;   C --> CD\[(coursedb)]

&#x20;   C2 --> CD

&#x20;   M --> MD\[(marksdb)]

```



\## Eureka Dashboard



URL: http://localhost:8761



The Eureka Dashboard displays the registered microservices and their instance status.



| Application | Registered Instances |

|---|---|

| STUDENT-SERVICE | 1 |

| COURSE-SERVICE | 2 |

| MARKS-SERVICE | 1 |



\## OpenFeign Clients



| Client | Target Service | Endpoint |

|---|---|---|

| StudentClient | student-service | /students/{id} |

| CourseClient | course-service | /courses/{id} |



\## REST API Endpoints



All existing Student Service, Course Service and Marks Service CRUD endpoints from Day 08 are retained.



\### Updated and Additional Marks Service APIs



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | /marks | Add marks after validating student and course |

| GET | /marks | Retrieve all marks |

| GET | /marks/{id} | Retrieve marks by ID |

| GET | /marks/student/{studentId} | Retrieve marks by student |

| GET | /marks/course/{courseId} | Retrieve marks by course |

| GET | /marks/details/{id} | Retrieve combined student, course and marks details |

| PUT | /marks/{id} | Update marks |

| DELETE | /marks/{id} | Delete marks |



\## Inter-Service Communication



1\. Marks Service receives a marks registration request.

2\. StudentClient retrieves student information from Student Service.

3\. CourseClient retrieves course information from Course Service.

4\. Spring Cloud LoadBalancer resolves available service instances.

5\. Marks are saved after successful student and course validation.



\## LoadBalancer Implementation



Two instances of Course Service run on ports 8082 and 8084 with the same registered application name.



Spring Cloud LoadBalancer distributes requests across the available instances. Both instances access the same Course Service database.



The second instance is started using the following program argument:



```text

\--server.port=8084

```



\## API Testing



| Test Case | Expected Result |

|---|---|

| Valid student and course registration | 200 OK |

| Invalid student ID | 404 Not Found |

| Invalid course ID | 404 Not Found |

| Retrieve complete marks details | 200 OK |

| Remote service unavailable | 503 Service Unavailable |

| Independent marks retrieval | 200 OK |

| Multiple Course Service instances | Requests distributed across available instances |



\## Execution Procedure



1\. Start the MySQL database server.

2\. Configure the DB\_PASSWORD environment variable for database-dependent services.

3\. Start Eureka Server on port 8761.

4\. Start Student Service on port 8081.

5\. Start Course Service on port 8082.

6\. Start Marks Service on port 8083.

7\. Open the Eureka Dashboard and verify service registration.

8\. Test OpenFeign communication using Postman.

9\. Start another Course Service instance on port 8084.

10\. Verify load balancing using repeated requests and application console logs.



\## Concepts Learned



\- Netflix OSS

\- Spring Cloud architecture

\- Service registration

\- Service discovery

\- Eureka Server and Client

\- Declarative REST clients

\- OpenFeign communication

\- Data Transfer Objects

\- Client-side load balancing

\- Round-robin request distribution

\- Horizontal scaling

\- Basic distributed exception handling



\## Note



This project extends the Day 08 microservices architecture by introducing centralized service discovery and inter-service communication. API Gateway, circuit breaker and event-driven communication will be implemented in subsequent exercises.

