package com.wtn.studentmanagement.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wtn.studentmanagement.entity.Student;
import com.wtn.studentmanagement.repository.StudentRepository;
import com.wtn.studentmanagement.repository.DepartmentRepository;
import com.wtn.studentmanagement.repository.CourseRepository;
import com.wtn.studentmanagement.exception.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService service;

    private Student student;

    @BeforeEach
    void setUp() {

        student = new Student(
                401,
                "Kalam",
                "CSE",
                "kalam@example.com",
                95
        );
    }

    @Test
    void testAddStudent() {

        when(repository.existsById(401)).thenReturn(false);
        when(repository.save(student)).thenReturn(student);

        Student result = service.addStudent(student);

        assertNotNull(result);
        assertEquals(401, result.getStudentId());
        assertEquals("Kalam", result.getStudentName());

        verify(repository, times(1)).save(student);
    }

    @Test
    void testGetStudentById() {

        when(repository.findById(401))
                .thenReturn(Optional.of(student));

        Student result = service.getStudentById(401);

        assertEquals("Kalam", result.getStudentName());
        assertEquals(95.0, result.getMarks());

        verify(repository, times(1)).findById(401);
    }

    @Test
    void testGetAllStudents() {

        when(repository.findAll())
                .thenReturn(List.of(student));

        List<Student> result = service.getAllStudents();

        assertEquals(1, result.size());
        assertEquals(401, result.get(0).getStudentId());

        verify(repository, times(1)).findAll();
    }

    @Test
    void testStudentNotFound() {

        when(repository.findById(9999))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> service.getStudentById(9999)
        );
    }

    @Test
    void testDeleteStudent() {

        when(repository.findById(401))
                .thenReturn(Optional.of(student));

        String result = service.deleteStudent(401);

        assertEquals("Student deleted successfully", result);

        verify(repository, times(1)).delete(student);
    }

    @Test
    void testDuplicateStudent() {

        when(repository.existsById(401))
                .thenReturn(true);

        assertThrows(
                DuplicateStudentException.class,
                () -> service.addStudent(student)
        );

        verify(repository, never()).save(any(Student.class));
    }

    @Test
    void testInvalidMarks() {

        student.setMarks(120);

        when(repository.existsById(401))
                .thenReturn(false);

        assertThrows(
                InvalidMarksException.class,
                () -> service.addStudent(student)
        );

        verify(repository, never()).save(any(Student.class));
    }

    @Test
    void testUpdateStudent() {

        Student updated = new Student(
                401,
                "Kalam",
                "CSE",
                "kalam@example.com",
                98
        );

        when(repository.findById(401))
                .thenReturn(Optional.of(student));

        when(repository.save(student))
                .thenReturn(student);

        Student result = service.updateStudent(401, updated);

        assertEquals(98.0, result.getMarks());

        verify(repository, times(1)).save(student);
    }
}