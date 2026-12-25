package com.example.bsx.aspect;

import java.util.Arrays;
import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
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
    @AfterReturning  (
        value = "@annotation(com.example.bsx.annotation.ToLog)", 
        returning = "returnedValue"
    )
    public void log(
    // note that there's no 
    // `ProceedingJoinPoint` because
    // we already know when to call the pointcut
    // (before aspect execution)
    // instead we provide a parameter 
    // with name that matches the value of
    // `returning` parameter of the advice
    // which gives the value returned
    // (and is optional)
    Object returnedValue) {
        logger.info("Method executed and returned " + returnedValue);
    }

}
