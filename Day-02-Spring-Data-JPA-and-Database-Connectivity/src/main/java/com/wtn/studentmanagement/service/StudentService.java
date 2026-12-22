package com.wtn.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wtn.studentmanagement.entity.Student;
import com.wtn.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student addStudent(Student student) {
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
}