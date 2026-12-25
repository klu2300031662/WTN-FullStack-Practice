package com.wtn.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wtn.studentmanagement.entity.Department;

public interface DepartmentRepository
        extends JpaRepository<Department, Integer> {

}