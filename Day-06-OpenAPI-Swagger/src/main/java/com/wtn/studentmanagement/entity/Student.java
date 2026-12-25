package com.wtn.studentmanagement.entity;

import java.util.ArrayList;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;

import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "students")
@Schema(description = "Represents a student record")

public class Student {

	@Id
	@Schema(
	    description = "Unique student identification number",
	    example = "601"
	)
	private int studentId;

	@NotBlank(message = "Student name cannot be empty")
	@Schema(
	    description = "Full name of the student",
	    example = "Kalam"
	)
	private String studentName;

	@Schema(
	    description = "Student department",
	    example = "CSE"
	)
	private String department;

	@NotBlank(message = "Email cannot be empty")
	@Email(message = "Email must be valid")
	@Schema(
	    description = "Student email address",
	    example = "kalam@example.com"
	)
	private String email;

	@Min(value = 0, message = "Marks must be at least 0")
	@Max(value = 100, message = "Marks must not exceed 100")
	@Schema(
	    description = "Marks obtained by the student",
	    example = "95",
	    minimum = "0",
	    maximum = "100"
	)
	private double marks;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department departmentDetails;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses = new ArrayList<>();

    public Student() {
    }

    public Student(int studentId, String studentName,
                   String department, String email, double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.email = email;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Department getDepartmentDetails() {
        return departmentDetails;
    }

    public void setDepartmentDetails(Department departmentDetails) {
        this.departmentDetails = departmentDetails;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}