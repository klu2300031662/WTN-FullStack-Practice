package com.wtn.studentmanagement.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.transaction.annotation.Transactional;

import org.junit.jupiter.api.BeforeEach;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest
@Transactional
class StudentControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    private final String studentJson = """
            {
                "studentId": 9001,
                "studentName": "Test Student",
                "department": "CSE",
                "email": "test@example.com",
                "marks": 95
            }
            """;

    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .build();
    }

    @Test
    void testAddStudent() throws Exception {

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(9001))
                .andExpect(jsonPath("$.studentName")
                        .value("Test Student"));
    }

    @Test
    void testGetAllStudents() throws Exception {

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testGetStudentById() throws Exception {

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isOk());

        mockMvc.perform(get("/students/9001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(9001));
    }

    @Test
    void testStudentNotFound() throws Exception {

        mockMvc.perform(get("/students/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error")
                        .value("Student not found with ID: 9999"));
    }

    @Test
    void testUpdateStudent() throws Exception {

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isOk());

        String updatedJson = """
                {
                    "studentId": 9001,
                    "studentName": "Updated Student",
                    "department": "CSE",
                    "email": "test@example.com",
                    "marks": 98
                }
                """;

        mockMvc.perform(put("/students/9001")
                .contentType(MediaType.APPLICATION_JSON)
                .content(updatedJson))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.marks").value(98));
    }

    @Test
    void testDeleteStudent() throws Exception {

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/students/9001"))
                .andExpect(status().isOk())
                .andExpect(content()
                        .string("Student deleted successfully"));

        mockMvc.perform(get("/students/9001"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testInvalidStudent() throws Exception {

        String invalidJson = """
                {
                    "studentId": 9001,
                    "studentName": "",
                    "department": "CSE",
                    "email": "invalid-email",
                    "marks": 120
                }
                """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.studentName").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.marks").exists());
    }

    @Test
    void testDuplicateStudent() throws Exception {

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isOk());

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(studentJson))
                .andExpect(status().isConflict());
    }
}