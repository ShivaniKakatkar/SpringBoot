package com.aopDemo.controller;

import com.aopDemo.dto.Student;
import com.aopDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student s = studentService.createStudent(student);

        return ResponseEntity.ok(s);
    }

    @GetMapping
    public ResponseEntity<String> getStudent(){
        String s = "All Student data";
        return ResponseEntity.ok(studentService.getStudent(s));
    }
}
