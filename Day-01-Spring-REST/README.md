\# Day 01 – Student Management REST API



\## Project Overview

A simple Student Management REST API developed using Spring Boot. It supports CRUD operations to create, retrieve, update, and delete student records.



\## Technologies Used

\- Java 21

\- Spring Boot

\- Maven

\- Spring Web

\- Postman



\## Student Attributes

\- Student ID

\- Student Name

\- Department

\- Email

\- Marks



\## REST API Endpoints



| HTTP Method | Endpoint | Description |

|---|---|---|

| POST | `/students` | Add a new student |

| GET | `/students` | Retrieve all students |

| GET | `/students/{id}` | Retrieve a student by ID |

| PUT | `/students/{id}` | Update student details |

| DELETE | `/students/{id}` | Delete a student |



\## Concepts Learned

\- REST API fundamentals

\- HTTP methods and status codes

\- Spring MVC annotations

\- RequestBody and PathVariable

\- ResponseEntity

\- CRUD operations

\- Testing REST APIs using Postman



\## Note

Student records are stored temporarily in an ArrayList. Data is lost when the application restarts.



