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
        return repository.findById(id).orElse(null);
    }

    public Student updateStudent(int id, Student student) {

        Student existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setStudentName(student.getStudentName());
            existing.setDepartment(student.getDepartment());
            existing.setEmail(student.getEmail());
            existing.setMarks(student.getMarks());

            return repository.save(existing);
        }

        return null;
    }

    public String deleteStudent(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Student deleted successfully";
        }

        return "Student not found";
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