\# Day 05 – Spring Testing and Mocking



\## Project Overview



This project extends the Student Management application by implementing automated unit testing, repository mocking and REST API integration testing using JUnit, Mockito and MockMvc.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Data JPA

5\. MySQL

6\. JUnit

7\. Mockito

8\. MockMvc



\## Features Implemented



\- Unit testing of StudentService

\- Repository mocking using Mockito

\- Dependency injection using @InjectMocks

\- Custom exception testing

\- REST API integration testing using MockMvc

\- Request validation testing

\- Transactional rollback after integration testing

\- Automated Maven test execution



\## Service Unit Test Cases



| Test Method | Description |

|---|---|

| testAddStudent | Verify student creation |

| testGetStudentById | Verify student retrieval by ID |

| testGetAllStudents | Verify retrieval of all students |

| testStudentNotFound | Verify student-not-found exception |

| testDeleteStudent | Verify student deletion |

| testDuplicateStudent | Verify duplicate student exception |

| testInvalidMarks | Verify invalid marks exception |

| testUpdateStudent | Verify student details update |



\## MockMvc Integration Test Cases



| Test Method | Expected HTTP Status |

|---|---|

| testAddStudent | 200 OK |

| testGetAllStudents | 200 OK |

| testGetStudentById | 200 OK |

| testStudentNotFound | 404 Not Found |

| testUpdateStudent | 200 OK |

| testDeleteStudent | 200 OK |

| testInvalidStudent | 400 Bad Request |

| testDuplicateStudent | 409 Conflict |



\## Test Execution Results



| Test Class | Tests | Passed | Failed |

|---|---:|---:|---:|

| StudentServiceTest | 8 | 8 | 0 |

| StudentControllerTest | 8 | 8 | 0 |

| StudentManagementApplicationTests | 1 | 1 | 0 |

| Total | 17 | 17 | 0 |



\- Errors: 0

\- Skipped: 0

\- Success Rate: 100%

\- Maven Build Status: BUILD SUCCESS



\## Concepts Learned



\- Unit testing and integration testing

\- @Test and @BeforeEach

\- @Mock and @InjectMocks

\- MockitoExtension

\- when() and thenReturn()

\- verify() and times()

\- assertEquals() and assertThrows()

\- @SpringBootTest

\- MockMvc request and response testing

\- JSON response validation using JsonPath

\- Transactional rollback

\- Maven Surefire test execution



\## Execution Command



`mvn test`



Configure the DB\_PASSWORD environment variable before executing the integration tests.



\## Note



This project is an extension of the Day 04 Student Management application. All 17 test cases were successfully executed using STS and Maven. Mockito is used for isolated service testing, while MockMvc integration tests use the actual Spring application context and MySQL database.

