package com.wtn.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wtn.studentmanagement.entity.Department;
import com.wtn.studentmanagement.repository.DepartmentRepository;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository repository;

    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        return repository.save(department);
    }

    @GetMapping
    public List<Department> getDepartments() {
        return repository.findAll();
    }

}