package com.wtn.studentmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wtn.studentmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByDepartment(String department);

    List<Student> findByStudentName(String studentName);

    List<Student> findByMarksGreaterThan(double marks);

    @Query("SELECT s FROM Student s WHERE s.marks BETWEEN :min AND :max")
    List<Student> findStudentsByMarksRange(
            @Param("min") double min,
            @Param("max") double max);

    @Query("SELECT s FROM Student s WHERE s.departmentDetails.departmentName = :name")
    List<Student> findStudentsByDepartmentName(
            @Param("name") String name);

    @Query("SELECT DISTINCT s FROM Student s JOIN s.courses c WHERE c.courseName = :name")
    List<Student> findStudentsByCourse(
            @Param("name") String name);

    @Query("SELECT AVG(s.marks) FROM Student s")
    Double findAverageMarks();

    @Query("SELECT s FROM Student s WHERE s.marks = (SELECT MAX(st.marks) FROM Student st)")
    List<Student> findTopStudents();
}