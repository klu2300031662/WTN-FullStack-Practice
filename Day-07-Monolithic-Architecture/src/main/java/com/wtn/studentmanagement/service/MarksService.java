package com.wtn.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.wtn.studentmanagement.entity.Marks;
import com.wtn.studentmanagement.repository.MarksRepository;
import com.wtn.studentmanagement.repository.StudentRepository;
import com.wtn.studentmanagement.repository.CourseRepository;
import com.wtn.studentmanagement.exception.StudentNotFoundException;
import com.wtn.studentmanagement.exception.InvalidMarksException;

@Service
public class MarksService {

    @Autowired
    private MarksRepository repository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Marks addMarks(Marks marks) {

        if (!studentRepository.existsById(marks.getStudentId())) {
            throw new StudentNotFoundException(
                "Student not found with ID: " + marks.getStudentId());
        }

        if (!courseRepository.existsById(marks.getCourseId())) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Course not found");
        }

        if (!Double.isFinite(marks.getMarksObtained())
                || marks.getMarksObtained() < 0
                || marks.getMarksObtained() > 100) {

            throw new InvalidMarksException(
                "Marks must be between 0 and 100");
        }

        marks.setMarksId(0);

        return repository.save(marks);
    }

    public List<Marks> getAllMarks() {
        return repository.findAll();
    }

    public Marks getMarksById(int id) {

        return repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Marks record not found"));
    }

    public List<Marks> getMarksByStudent(int studentId) {
        return repository.findByStudentId(studentId);
    }

    public List<Marks> getMarksByCourse(int courseId) {
        return repository.findByCourseId(courseId);
    }

    public Marks updateMarks(int id, Marks marks) {

        Marks existing = getMarksById(id);

        if (!Double.isFinite(marks.getMarksObtained())
                || marks.getMarksObtained() < 0
                || marks.getMarksObtained() > 100) {

            throw new InvalidMarksException(
                "Marks must be between 0 and 100");
        }

        existing.setMarksObtained(marks.getMarksObtained());

        return repository.save(existing);
    }

    public String deleteMarks(int id) {

        Marks marks = getMarksById(id);

        repository.delete(marks);

        return "Marks deleted successfully";
    }
}