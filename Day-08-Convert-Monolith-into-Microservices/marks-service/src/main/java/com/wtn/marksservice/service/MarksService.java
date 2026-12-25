package com.wtn.marksservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.wtn.marksservice.entity.Marks;
import com.wtn.marksservice.repository.MarksRepository;

@Service
public class MarksService {

    @Autowired
    private MarksRepository repository;

    public Marks addMarks(Marks marks) {

        marks.setMarksId(0);

        return repository.save(marks);
    }

    public List<Marks> getAllMarks() {
        return repository.findAll();
    }

    public Marks getMarksById(int id) {

        return repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Marks not found"));
    }

    public List<Marks> getMarksByStudent(int studentId) {
        return repository.findByStudentId(studentId);
    }

    public List<Marks> getMarksByCourse(int courseId) {
        return repository.findByCourseId(courseId);
    }

    public Marks updateMarks(int id, Marks marks) {

        Marks existing = getMarksById(id);

        existing.setMarksObtained(marks.getMarksObtained());

        return repository.save(existing);
    }

    public String deleteMarks(int id) {

        repository.delete(getMarksById(id));

        return "Marks deleted successfully";
    }
}