package com.aopDemo.annotations;

import java.lang.annotation.*;

//Marker Annotation
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TrackExecutionTime {
    long warnAlert() default 2000;
    String operation() default "";
}
