package com.aopDemo.aspect;

import com.aopDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.io.StringReader;

@Component
@Aspect
public class LoggingAspect {

    @Before("com.aopDemo.aspect.ApplicationPointcuts.publicServiceMethod()")
    public void logBeforeMethod(){
        System.out.println("Method Intercepted");
    }

//    @Before(
//         value = "execution(" +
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


//    @AfterThrowing(
//            value = "execution(* com.aopDemo.service.StudentService.createStudent(..))",
//            throwing = "exception"
//            )
//    public void logAfterThrowingMethod(Throwable exception){
//        System.out.println("Some error occurred");
//        System.out.println(exception.getClass().getName());
//        System.out.println(exception.getMessage());
//    }

//    It is like the finally block
//    @After(
//      value = "execution(* com.aopDemo.service.StudentService.createStudent(..))")
//    public void logAfterMethod(){
//        System.out.println("logAfterMethod called");
//    }



//    @Around(
//            value = "execution(* com.aopDemo.service.StudentService.createStudent(..))")
//    public Student logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("Starting :"+ joinPoint.getSignature().getName());
//
//        try {
//            Student student = (Student) joinPoint.proceed();
//            System.out.println("Execution Successful");
//            return student;
//        }catch (Exception e){
//            System.out.println("Execution Failed");
//
//            throw e;
//        }finally {
//            System.out.println("Execution Completed");
//        }
//
//    }

//    @Around(value = "execution(* com.aopDemo.service.StudentService.dummyMethod(..))")
//    public Object logAroundDummyMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        Object[] arr = joinPoint.getArgs();

//        String originalString = (String) arr[0];
//
//        String modifiedString = originalString.toUpperCase();
//
//        Object[] modifiedArr = {modifiedString};
//
//        String returnType = (String) joinPoint.proceed(modifiedArr);
//        returnType += " : String Intercepted";
//        return returnType;

//        String return1 = (String) joinPoint.proceed();
//        System.out.println("Again calling dummyMethod");
//        String return2 = (String) joinPoint.proceed();
//        return return2;
//    }
}
