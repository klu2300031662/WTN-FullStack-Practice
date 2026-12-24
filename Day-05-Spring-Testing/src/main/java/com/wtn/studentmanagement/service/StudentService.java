package com.wtn.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wtn.studentmanagement.entity.Student;
import com.wtn.studentmanagement.repository.StudentRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.wtn.studentmanagement.entity.Course;
import com.wtn.studentmanagement.repository.CourseRepository;
import com.wtn.studentmanagement.repository.DepartmentRepository;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;

import com.wtn.studentmanagement.exception.StudentNotFoundException;
import com.wtn.studentmanagement.exception.DuplicateStudentException;
import com.wtn.studentmanagement.exception.InvalidMarksException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;
    
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Transactional
    public Student addStudent(Student student) {

        if (repository.existsById(student.getStudentId())) {
            throw new DuplicateStudentException(
                    "Student already exists with ID: "
                    + student.getStudentId());
        }

        validateMarks(student.getMarks());

        if (student.getDepartmentDetails() != null) {

            int id = student.getDepartmentDetails().getDepartmentId();

            student.setDepartmentDetails(
                    departmentRepository.findById(id).orElseThrow());

            student.setDepartment(
                    student.getDepartmentDetails().getDepartmentName());
        }

        List<Course> courses = new ArrayList<>();

        if (student.getCourses() != null) {

            for (Course course : student.getCourses()) {

                courses.add(courseRepository
                        .findById(course.getCourseId())
                        .orElseThrow());
            }
        }

        student.setCourses(courses);

        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {

        return repository.findById(id).orElseThrow(
                () -> new StudentNotFoundException(
                        "Student not found with ID: " + id));
    }

    public Student updateStudent(int id, Student student) {

        Student existing = getStudentById(id);

        validateMarks(student.getMarks());

        existing.setStudentName(student.getStudentName());

        if (existing.getDepartmentDetails() != null) {
            existing.setDepartment(
                existing.getDepartmentDetails().getDepartmentName());
        } else {
            existing.setDepartment(student.getDepartment());
        }

        existing.setEmail(student.getEmail());
        existing.setMarks(student.getMarks());

        return repository.save(existing);
    }

    public String deleteStudent(int id) {

        Student student = getStudentById(id);

        repository.delete(student);

        return "Student deleted successfully";
    }
    
    private void validateMarks(double marks) {

        if (!Double.isFinite(marks) || marks < 0 || marks > 100) {

            throw new InvalidMarksException(
                    "Marks must be between 0 and 100");
        }
    }

    public List<Student> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<Student> getByStudentName(String name) {
        return repository.findByStudentName(name);
    }

    public List<Student> getByMarks(double marks) {
        return repository.findByMarksGreaterThan(marks);
    }
    
    public Page<Student> getStudentsByPage(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable);
    }

    public List<Student> sortByName() {

        return repository.findAll(
                Sort.by("studentName").ascending());
    }

    public List<Student> sortByMarks() {

        return repository.findAll(
                Sort.by("marks").descending());
    }
    public List<Student> getStudentsByMarksRange(double min, double max) {
        return repository.findStudentsByMarksRange(min, max);
    }

    public List<Student> getStudentsByDepartmentName(String name) {
        return repository.findStudentsByDepartmentName(name);
    }

    public List<Student> getStudentsByCourse(String name) {
        return repository.findStudentsByCourse(name);
    }

    public Double getAverageMarks() {
        return repository.findAverageMarks();
    }

    public List<Student> getTopStudents() {
        return repository.findTopStudents();
    }
}