package com.aopDemo.service;

import com.aopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService{

    @Override
    public Student createStudent(Student student){
        System.out.println("Student Saved");
//        throw new RuntimeException("Some error happened");
        return student;
    }

    @Override
    public String dummyMethod(String s){
        System.out.println("dummyMethod called");
        return s;
    }
}
