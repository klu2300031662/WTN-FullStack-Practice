package com.wtn.studentmanagement.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wtn.studentmanagement.entity.Department;
import com.wtn.studentmanagement.repository.DepartmentRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/departments")
@Tag(
    name = "Department Management",
    description = "APIs for managing departments"
)
public class DepartmentController {

    @Autowired
    private DepartmentRepository repository;

    @Operation(summary = "Create a new department")
    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        return repository.save(department);
    }

    @Operation(summary = "Retrieve all departments")
    @GetMapping
    public List<Department> getDepartments() {
        return repository.findAll();
    }

}