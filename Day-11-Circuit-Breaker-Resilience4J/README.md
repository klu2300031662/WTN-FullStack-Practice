

\# Day-11 - Circuit Breaker using Resilience4J



\## Project Overview



This project implements fault tolerance in the Student

Management Microservices application using Resilience4J.



The circuit breaker protects communication between

Student Service and Course Service and provides a

fallback response when Course Service is unavailable.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Resilience4J

4\. Spring Cloud Gateway

5\. Netflix Eureka

6\. OpenFeign

7\. Spring Cloud LoadBalancer

8\. Spring Data JPA

9\. MySQL

10\. Maven

11\. Postman



\## Microservices Implemented



| Application | Port |

|---|---|

| Eureka Server | 8761 |

| Student Service | 8081 |

| Course Service | 8082 |

| Marks Service | 8083 |

| API Gateway | 8086 |



\## Features Implemented



\- Resilience4J integration in Student Service

\- Circuit breaker configuration

\- Failure rate monitoring

\- Count-based sliding window

\- Fallback response mechanism

\- Course Service failure simulation

\- Automatic circuit breaker state transitions

\- Circuit breaker status monitoring

\- Service recovery verification

\- Fault isolation between microservices



\## System Architecture



```mermaid

flowchart TD

&#x20;   A\[Client / Postman] --> B\[API Gateway : 8086]

&#x20;   B --> C\[Student Service : 8081]

&#x20;   B --> D\[Course Service : 8082]

&#x20;   B --> E\[Marks Service : 8083]



&#x20;   C --> F\[Resilience4J Circuit Breaker]

&#x20;   F -->|Successful Request| D

&#x20;   F -->|Failed or Blocked Request| G\[Fallback Response]



&#x20;   B -.-> H\[Eureka Server : 8761]

&#x20;   C -.-> H

&#x20;   D -.-> H

&#x20;   E -.-> H



&#x20;   C --> I\[(studentdb\_ms)]

&#x20;   D --> J\[(coursedb)]

&#x20;   E --> K\[(marksdb)]

```



\## Circuit Breaker Configuration



| Parameter | Value |

|---|---|

| Circuit Breaker Name | courseService |

| Failure Rate Threshold | 50% |

| Sliding Window Size | 4 |

| Minimum Number of Calls | 4 |

| Wait Duration in OPEN State | 30 seconds |

| Permitted Calls in HALF\_OPEN | 2 |

| Automatic State Transition | Enabled |

| Sliding Window Type | COUNT\_BASED |



\## Circuit Breaker States



\### CLOSED



Requests are forwarded to Course Service normally.

The circuit breaker monitors successful and failed calls.



\### OPEN



Requests are blocked when the configured failure rate

threshold is reached. The fallback method is executed

without sending further requests to Course Service.



\### HALF\_OPEN



After the configured wait duration, limited trial requests

are permitted to verify whether Course Service has recovered.



\## State Transition Diagram



```mermaid

stateDiagram-v2

&#x20;   \[\*] --> CLOSED

&#x20;   CLOSED --> OPEN : Failure threshold reached

&#x20;   OPEN --> HALF\_OPEN : Wait duration completed

&#x20;   HALF\_OPEN --> CLOSED : Successful recovery

&#x20;   HALF\_OPEN --> OPEN : Failure threshold reached

```



\## API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| GET | /api/students | Retrieve student records |

| GET | /api/students/course/{courseId} | Retrieve course details with fault tolerance |

| GET | /api/students/circuit-breaker/status | Monitor circuit breaker state and metrics |

| GET | /api/courses | Retrieve course records |

| GET | /api/marks | Retrieve marks records |



Gateway Base URL: http://localhost:8086



\## Successful Response



```json

{

&#x20;   "status": "SUCCESS",

&#x20;   "course": {

&#x20;       "courseId": 501,

&#x20;       "courseName": "Java Programming",

&#x20;       "department": "CSE",

&#x20;       "credits": 4

&#x20;   },

&#x20;   "circuitBreakerState": "CLOSED"

}

```



\## Fallback Response



```json

{

&#x20;   "status": "FALLBACK",

&#x20;   "courseId": 501,

&#x20;   "message": "Course Service is temporarily unavailable. Try again later.",

&#x20;   "circuitBreakerState": "OPEN",

&#x20;   "exception": "CallNotPermittedException"

}

```



\## Test Scenarios



| Scenario | Expected Result |

|---|---|

| Course Service running | Successful course response |

| Course Service stopped | Fallback response |

| Failure threshold reached | CLOSED to OPEN |

| Request during OPEN state | Request blocked |

| Wait duration completed | OPEN to HALF\_OPEN |

| Successful recovery requests | HALF\_OPEN to CLOSED |

| Student API during Course Service failure | Student records returned |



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

7\. Verify all services in the Eureka dashboard.

8\. Execute the course details endpoint through Gateway.

9\. Verify the CLOSED circuit breaker state.

10\. Stop Course Service to simulate failure.

11\. Verify the fallback response.

12\. Send requests until the circuit enters OPEN state.

13\. Wait 30 seconds and verify HALF\_OPEN state.

14\. Restart Course Service.

15\. Verify successful recovery and CLOSED state.

16\. Verify independent Student Service functionality.



\## Concepts Learned



\- Fault tolerance in microservices

\- Resilience4J Circuit Breaker

\- Failure rate threshold

\- Sliding window mechanism

\- Fallback methods

\- CLOSED, OPEN and HALF\_OPEN states

\- Service failure simulation

\- Automatic service recovery

\- Circuit breaker metrics

\- Fault isolation



\## Note



This project is developed as part of the Wipro TalentNext

Full Stack Development Hands-on Practice.



