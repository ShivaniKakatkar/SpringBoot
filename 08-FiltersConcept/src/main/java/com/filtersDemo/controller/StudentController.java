package com.filtersDemo.controller;

import com.filtersDemo.dto.ResponseDTO;
import com.filtersDemo.dto.Student;
import com.filtersDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> createStudent(@RequestBody Student student){
        ResponseDTO responseDTO = studentService.createStudent(student);
        return ResponseEntity.ok(responseDTO);
    }
}
