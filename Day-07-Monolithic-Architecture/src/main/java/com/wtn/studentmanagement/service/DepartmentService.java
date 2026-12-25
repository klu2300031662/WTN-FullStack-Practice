package com.wtn.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wtn.studentmanagement.entity.Department;
import com.wtn.studentmanagement.repository.DepartmentRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public Department addDepartment(Department department) {
        return repository.save(department);
    }

    public List<Department> getDepartments() {
        return repository.findAll();
    }
}