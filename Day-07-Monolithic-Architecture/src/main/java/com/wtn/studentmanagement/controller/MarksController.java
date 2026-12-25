package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wtn.studentmanagement.entity.Marks;
import com.wtn.studentmanagement.service.MarksService;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/marks")
@Tag(name = "Marks Management",
     description = "APIs for managing student marks")
public class MarksController {

    @Autowired
    private MarksService service;

    @PostMapping
    @Operation(summary = "Add student marks")
    public Marks addMarks(@Valid @RequestBody Marks marks) {

        return service.addMarks(marks);
    }

    @GetMapping
    @Operation(summary = "Retrieve all marks")
    public List<Marks> getAllMarks() {

        return service.getAllMarks();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retrieve marks by ID")
    public Marks getMarksById(@PathVariable int id) {

        return service.getMarksById(id);
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Retrieve marks by student ID")
    public List<Marks> getMarksByStudent(
            @PathVariable int studentId) {

        return service.getMarksByStudent(studentId);
    }

    @GetMapping("/course/{courseId}")
    @Operation(summary = "Retrieve marks by course ID")
    public List<Marks> getMarksByCourse(
            @PathVariable int courseId) {

        return service.getMarksByCourse(courseId);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student marks")
    public Marks updateMarks(
            @PathVariable int id,
            @Valid @RequestBody Marks marks) {

        return service.updateMarks(id, marks);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete marks record")
    public String deleteMarks(@PathVariable int id) {

        return service.deleteMarks(id);
    }
}