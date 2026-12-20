package com.aopDemo.aspect;

import com.aopDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before(value = "execution(" +
//            "String com.aopDemo.service.StudentService.createStudent())")
//    public void logBeforeMethod(JoinPoint joinPoint){
//        Object[] arr = joinPoint.getArgs();
//
//        System.out.println("Student is going to save");
//
//        boolean allowed = false;
//        if(!allowed){
//            throw new RuntimeException("Method Execution not allowed");
//        }
//    }


//    @AfterReturning(value = "execution(" +
//        "* com.aopDemo.service.StudentService" +
//                ".createStudent(..))",
//        returning = "result")
//    public void logAfterReturningMethod(Student result){
//        System.out.println("logAfterReturningMethod() called");
//        result.setName("Shivani");
//        result.setAge(21);
//
//        System.out.println("Intercepted createStudent()");
//    }


//    @AfterThrowing(value = "execution(* com.aopDemo.service.StudentService.createStudent(..))",
//            throwing = "exception"
//            )
//    public void logAfterThrowingMethod(Throwable exception){
//        System.out.println("Some error occurred");
//        System.out.println(exception.getClass().getName());
//        System.out.println(exception.getMessage());
//    }

    @After(value = "execution(* com.aopDemo.service.StudentService.createStudent(..))")
    public void logAfterMethod(){
        System.out.println("logAfterMethod called");
    }
}
