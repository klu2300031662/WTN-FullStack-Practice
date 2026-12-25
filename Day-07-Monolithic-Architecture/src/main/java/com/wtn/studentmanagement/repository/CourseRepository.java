package com.wtn.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wtn.studentmanagement.entity.Course;

public interface CourseRepository
        extends JpaRepository<Course, Integer> {

}