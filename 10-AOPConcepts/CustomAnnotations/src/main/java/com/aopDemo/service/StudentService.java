package com.aopDemo.service;

import com.aopDemo.annotations.TrackExecutionTime;
import com.aopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @TrackExecutionTime(
            warnAlert = 2000,
            operation = "Creating New Student"
    )
    public Student createStudent(Student student){
        System.out.println("Student Saved");
        return student;
    }

    @TrackExecutionTime(
            warnAlert = 1500,
            operation = "Get Student Method"
    )
    public String getStudent(String s){
        System.out.println(s);
        try{
            Thread.sleep(1999);
        }catch (Exception e){}
        return s;
    }

    public int dummyMethod(String s){
        return 0;
    }
}
