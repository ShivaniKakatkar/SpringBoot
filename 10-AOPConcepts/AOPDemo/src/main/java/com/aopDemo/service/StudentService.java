package com.aopDemo.service;

import com.aopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public interface StudentService {
    Student createStudent(Student student);
    String dummyMethod(String s);
}
