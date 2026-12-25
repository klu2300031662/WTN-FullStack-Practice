package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wtn.studentmanagement.entity.Course;
import com.wtn.studentmanagement.repository.CourseRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/courses")
@Tag(
    name = "Course Management",
    description = "APIs for managing courses"
)
public class CourseController {

    @Autowired
    private CourseRepository repository;

    @Operation(summary = "Create a new course")
    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return repository.save(course);
    }

    @Operation(summary = "Retrieve all courses")
    @GetMapping
    public List<Course> getCourses() {
        return repository.findAll();
    }

}