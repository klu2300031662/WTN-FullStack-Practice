\# Day 03 – Spring Data JPA Advanced Operations



\## Project Overview



This project extends the Student Management REST API by implementing pagination, sorting, entity relationships and custom JPQL queries using Spring Data JPA and MySQL.



\## Technologies Used



1\. Java 21

2\. Spring Boot

3\. Maven

4\. Spring Data JPA

5\. Hibernate

6\. MySQL

7\. Postman



\## Features Implemented



\- Student CRUD operations

\- Pagination of student records

\- Sorting students by name and marks

\- Department-based filtering

\- One-to-One entity relationship

\- One-to-Many entity relationship

\- Many-to-Many entity relationship

\- Custom JPQL queries



\## Entity Relationships



| Entities | Relationship |

|---|---|

| Student and Address | One-to-One |

| Department and Students | One-to-Many |

| Students and Courses | Many-to-Many |



\## Database Tables



\- students

\- address

\- department

\- course

\- student\_courses



\## REST API Endpoints



| HTTP Method | Endpoint | Description |

|---|---|---|

| GET | /students | Retrieve all students |

| GET | /students/{id} | Retrieve student by ID |

| POST | /students | Add a student |

| PUT | /students/{id} | Update student details |

| DELETE | /students/{id} | Delete a student |

| GET | /students/department/{department} | Filter by department |

| GET | /students/name/{name} | Filter by name |

| GET | /students/marks/{marks} | Filter by marks |

| GET | /students/page?page=0\&size=2 | Retrieve paginated records |

| GET | /students/sort/name | Sort students by name |

| GET | /students/sort/marks | Sort students by marks |

| POST | /departments | Create a department |

| GET | /departments | Retrieve departments |

| POST | /courses | Create a course |

| GET | /courses | Retrieve courses |

| GET | /students/jpql/marks?min=80\&max=100 | Retrieve students within a marks range |

| GET | /students/jpql/department/{name} | Retrieve students using department relationship |

| GET | /students/jpql/course/{name} | Retrieve students enrolled in a course |

| GET | /students/jpql/average | Calculate average marks |

| GET | /students/jpql/top | Retrieve top-scoring students |



\## Concepts Learned



\- Pagination using Pageable and PageRequest

\- Sorting using Sort

\- Entity relationship mapping using JPA annotations

\- Primary keys and foreign keys

\- Junction tables

\- Cascade operations

\- Lazy and eager fetching

\- Custom JPQL queries using @Query

\- Named parameters using @Param

\- JPQL joins, aggregate functions and subqueries



\## Note



This project is an extension of the Day 02 Student Management application. Student records and entity relationships are stored in MySQL. All implemented REST API endpoints were tested using Postman. The application runs on port 8585.

