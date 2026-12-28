package com.aopDemo.aspect;

import com.aopDemo.annotations.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {

    @Around("@annotation(trackExecutionTime)")
    public Object measureExecution(ProceedingJoinPoint joinPoint,
                                   TrackExecutionTime trackExecutionTime)
            throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        }finally {
            long end = System.currentTimeMillis();
            long duration = end - start;

            String operation = trackExecutionTime.operation();
            if (operation.isBlank()){
                operation = joinPoint.getSignature().getName();
            }

            long warnAlert = trackExecutionTime.warnAlert();
            if (duration >= warnAlert){
                System.out.println("SLOW OPERATION ALERT:\nTime taken by "+operation+" : "+duration);
            }else {
                System.out.println("Time taken by "+operation+" : "+duration);
            }

        }
    }
}
