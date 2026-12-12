package com.aopDemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before(value = "execution(String com.aopDemo.service.StudentService.createStudent())")
    public void logBeforeMethod(){
        System.out.println("Student is going to save");
    }
}
