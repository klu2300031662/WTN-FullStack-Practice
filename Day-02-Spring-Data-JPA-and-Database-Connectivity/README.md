\# Day 02 – Spring Data JPA and Database Connectivity



\## Project Overview



A Student Management REST API developed using Spring Boot, Spring Data JPA and MySQL. It supports CRUD operations and custom repository methods to retrieve student records based on department, student name and marks. Student records are stored permanently in a MySQL database.



\## Technologies Used:



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Web

5\. Spring Data JPA

6\. Hibernate

7\. MySQL

8\. Postman



\## Student Attributes:



\- Student ID

\- Student Name

\- Department

\- Email

\- Marks



\## REST API Endpoints:



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | `/students` | Add a new student |

| GET | `/students` | Retrieve all students |

| GET | `/students/{id}` | Retrieve a student by ID |

| PUT | `/students/{id}` | Update student details |

| DELETE | `/students/{id}` | Delete a student |

| GET | `/students/department/{department}` | Retrieve students by department |

| GET | `/students/name/{name}` | Retrieve students by name |

| GET | `/students/marks/{marks}` | Retrieve students with marks greater than the given value |



\## Concepts Learned:



\- Spring Data JPA

\- Object Relational Mapping (ORM)

\- Hibernate

\- MySQL database connectivity

\- Entity and primary key annotations

\- JpaRepository

\- Repository and service layers

\- Dependency Injection

\- Derived query methods

\- Database CRUD operations

\- Testing REST APIs using Postman

\- Data persistence



\## Database Configuration:



Database Name: `studentdb`



Table Name: `students`



Configure the MySQL password using the `DB\_PASSWORD` environment variable before running the application.



\## Note:



Unlike Day-01, student records are stored permanently in a MySQL database instead of an ArrayList. Data is retained even after restarting the application. Hibernate automatically creates and updates the database table.

