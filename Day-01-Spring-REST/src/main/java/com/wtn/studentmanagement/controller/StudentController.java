package com.wtn.studentmanagement.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wtn.studentmanagement.model.Student;


@RestController
@RequestMapping("/students")
public class StudentController {
	private List<Student> students = new ArrayList<>();
	private int nextId = 1;
	
	@GetMapping
	public List<Student> getAllStudents(){
		return students;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id){
		for(Student student: students) {
			if(student.getStudentId() == id) {
				return ResponseEntity.ok(student);
			}
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody Student student){
		student.setStudentId(nextId++);
		students.add(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(student);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student updatedStudent){
		for(Student student: students) {
			if(student.getStudentId() == id) {
				student.setStudentName(updatedStudent.getStudentName());
				student.setDepartment(updatedStudent.getDepartment());
				student.setEmail(updatedStudent.getEmail());
				student.setMarks(updatedStudent.getMarks());
				return ResponseEntity.ok(student);
			}		
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable int id) {

	    boolean removed = students.removeIf(
	        student -> student.getStudentId() == id
	    );

	    if (removed) {
	        return ResponseEntity.ok("Student deleted successfully");
	    }

	    return ResponseEntity.status(HttpStatus.NOT_FOUND)
	            .body("Student Not Found");
	}
}
