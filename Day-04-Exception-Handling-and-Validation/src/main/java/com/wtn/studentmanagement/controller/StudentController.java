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

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(
            @Valid @RequestBody Student student) {

        return service.addStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @Valid @RequestBody Student student) {

        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }

    @GetMapping("/department/{department}")
    public List<Student> getByDepartment(
            @PathVariable String department) {
        return service.getByDepartment(department);
    }

    @GetMapping("/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return service.getByStudentName(name);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> getByMarks(@PathVariable double marks) {
        return service.getByMarks(marks);
    }
    
    @GetMapping("/page")
    public Page<Student> getStudentsByPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size) {

        return service.getStudentsByPage(page, size);
    }

    @GetMapping("/sort/name")
    public List<Student> sortByName() {

        return service.sortByName();
    }

    @GetMapping("/sort/marks")
    public List<Student> sortByMarks() {

        return service.sortByMarks();
    }
    @GetMapping("/jpql/marks")
    public List<Student> getStudentsByMarksRange(
            @RequestParam double min,
            @RequestParam double max) {

        return service.getStudentsByMarksRange(min, max);
    }

    @GetMapping("/jpql/department/{name}")
    public List<Student> getStudentsByDepartmentName(
            @PathVariable String name) {

        return service.getStudentsByDepartmentName(name);
    }

    @GetMapping("/jpql/course/{name}")
    public List<Student> getStudentsByCourse(
            @PathVariable String name) {

        return service.getStudentsByCourse(name);
    }

    @GetMapping("/jpql/average")
    public Double getAverageMarks() {

        return service.getAverageMarks();
    }

    @GetMapping("/jpql/top")
    public List<Student> getTopStudents() {

        return service.getTopStudents();
    }
}