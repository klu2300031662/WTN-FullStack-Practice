package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wtn.studentmanagement.entity.Department;
import com.wtn.studentmanagement.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/departments")
@Tag(name = "Department Management",
     description = "APIs for managing departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping
    @Operation(summary = "Create a new department")
    public Department addDepartment(
            @RequestBody Department department) {

        return service.addDepartment(department);
    }

    @GetMapping
    @Operation(summary = "Retrieve all departments")
    public List<Department> getDepartments() {

        return service.getDepartments();
    }
}