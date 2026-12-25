package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wtn.studentmanagement.entity.Student;
import com.wtn.studentmanagement.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
@Tag(
    name = "Student Management",
    description = "APIs for managing student records"
)
public class StudentController {

    @Autowired
    private StudentService service;

    @Operation(
	    summary = "Register a new student",
	    description = "Creates a student record in the database"
	)
	@ApiResponses({
	    @ApiResponse(responseCode = "200",
	        description = "Student registered successfully"),
	    @ApiResponse(responseCode = "400",
	        description = "Invalid student details",
	        content = @Content),
	    @ApiResponse(responseCode = "409",
	        description = "Student ID already exists",
	        content = @Content)
	})
    
	@PostMapping
	public Student addStudent(
	        @Valid @RequestBody Student student) {

	    return service.addStudent(student);
	}

    @Operation(
	    summary = "Retrieve all students",
	    description = "Returns all registered student records"
	)
	@ApiResponse(
	    responseCode = "200",
	    description = "Students retrieved successfully"
	)
	@GetMapping
	public List<Student> getAllStudents() {

	    return service.getAllStudents();
	}

    @Operation(
	    summary = "Retrieve student by ID",
	    description = "Returns the student matching the given ID"
	)
	@ApiResponses({
	    @ApiResponse(responseCode = "200",
	        description = "Student found"),
	    @ApiResponse(responseCode = "404",
	        description = "Student not found",
	        content = @Content)
	})
	@GetMapping("/{id}")
	public Student getStudentById(
	        @Parameter(
	            description = "Unique student ID",
	            example = "201",
	            required = true
	        )
	        @PathVariable int id) {

	    return service.getStudentById(id);
	}

    @Operation(
	    summary = "Update student details",
	    description = "Updates an existing student record"
	)
	@ApiResponses({
	    @ApiResponse(responseCode = "200",
	        description = "Student updated successfully"),
	    @ApiResponse(responseCode = "400",
	        description = "Invalid student details",
	        content = @Content),
	    @ApiResponse(responseCode = "404",
	        description = "Student not found",
	        content = @Content)
	})
	@PutMapping("/{id}")
	public Student updateStudent(
	        @Parameter(
	            description = "Student ID to update",
	            example = "201"
	        )
	        @PathVariable int id,
	        @Valid @RequestBody Student student) {

	    return service.updateStudent(id, student);
	}

    @Operation(
	    summary = "Delete a student",
	    description = "Removes a student record from the database"
	)
	@ApiResponses({
	    @ApiResponse(responseCode = "200",
	        description = "Student deleted successfully"),
	    @ApiResponse(responseCode = "404",
	        description = "Student not found",
	        content = @Content)
	})
	@DeleteMapping("/{id}")
	public String deleteStudent(
	        @Parameter(
	            description = "Student ID to delete",
	            example = "201"
	        )
	        @PathVariable int id) {

	    return service.deleteStudent(id);
	}
    
    @Operation(summary = "Filter students by department")
    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(
            @PathVariable String department) {
        return service.getByDepartment(department);
    }

    @Operation(summary = "Search students by name")
    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return service.getByStudentName(name);
    }
    
    @Operation(summary = "Filter students by minimum marks")
    @GetMapping("/marks/{marks}")
    public List<Student> getByMarks(@PathVariable double marks) {
        return service.getByMarks(marks);
    }
    
    @Operation(
	    summary = "Retrieve paginated students",
	    description = "Returns student records page by page"
	)
	@ApiResponse(
	    responseCode = "200",
	    description = "Page retrieved successfully"
	)
	@GetMapping("/page")
	public Page<Student> getStudentsByPage(

	        @Parameter(
	            description = "Page number starting from zero",
	            example = "0"
	        )
	        @RequestParam(defaultValue = "0") int page,

	        @Parameter(
	            description = "Number of students per page",
	            example = "2"
	        )
	        @RequestParam(defaultValue = "2") int size) {

	    return service.getStudentsByPage(page, size);
	}

    @Operation(summary = "Sort students by name")
    @GetMapping("/sort/name")
    public List<Student> sortByName() {

        return service.sortByName();
    }

    @Operation(summary = "Sort students by marks")
    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {

        return service.sortByMarks();
    }
    
    @Operation(summary = "Find students within marks range")
    @GetMapping("/jpql/marks")
    public List<Student> getStudentsByMarksRange(
            @RequestParam double min,
            @RequestParam double max) {

        return service.getStudentsByMarksRange(min, max);
    }

    @Operation(summary = "Find students using department relationship")
    @GetMapping("/jpql/department/{name}")
    public List<Student> getStudentsByDepartmentName(
            @PathVariable String name) {

        return service.getStudentsByDepartmentName(name);
    }

    @Operation(summary = "Find students enrolled in a course")
    @GetMapping("/jpql/course/{name}")
    public List<Student> getStudentsByCourse(
            @PathVariable String name) {

        return service.getStudentsByCourse(name);
    }

    @Operation(summary = "Calculate average student marks")
    @GetMapping("/jpql/average")
    public Double getAverageMarks() {

        return service.getAverageMarks();
    }
    
    @Operation(summary = "Retrieve top-scoring students")
    @GetMapping("/jpql/top")
    public List<Student> getTopStudents() {

        return service.getTopStudents();
    }
}