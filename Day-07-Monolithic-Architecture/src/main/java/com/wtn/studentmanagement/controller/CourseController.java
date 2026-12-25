package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wtn.studentmanagement.entity.Course;
import com.wtn.studentmanagement.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/courses")
@Tag(name = "Course Management",
     description = "APIs for managing courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping
    @Operation(summary = "Create a new course")
    public Course addCourse(@RequestBody Course course) {

        return service.addCourse(course);
    }

    @GetMapping
    @Operation(summary = "Retrieve all courses")
    public List<Course> getCourses() {

        return service.getCourses();
    }
}