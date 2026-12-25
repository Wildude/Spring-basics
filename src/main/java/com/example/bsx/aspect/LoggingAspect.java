package com.example.bsx.aspect;

import java.util.Arrays;
import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.example.bsx.model.Comment;

// aspect class
@Component 
@Aspect 
public class LoggingAspect {
    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    // this version of log will intercept
    // a custom annotated method

    // advice annotation
    // the expression language is called
    // "aspectj pointcut language"

    //
    @Around ("@annotation(com.example.bsx.annotation.ToLog)")
    public Object log(
    // `ProceedingJoinPoint` represents
    //  the intercepted method
    ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        Object [] arguments = joinPoint.getArgs();
        logger.info("Method " + methodName + 
        " with parameters " + Arrays.asList(arguments) +
        " will execute");
        // ( this throws an exception )
        // ( which should be handled )
        // tells to delegate to the actual method
        Object retvalue = joinPoint.proceed(); 
        logger.info("Method executed and returned " + retvalue);
        return retvalue;
    }

}
