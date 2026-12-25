package com.example.bsx.aspect;

//import java.util.Arrays;
import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//import com.example.bsx.model.Comment;

// aspect class
@Component 
@Aspect 
@Order (1)
public class LoggingAspect {
    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    // this version of log will intercept
    // a custom annotated method

    // advice annotation
    // the expression language is called
    // "aspectj pointcut language"

    //
    @Around  ("@annotation(com.example.bsx.annotation.ToLog)")
    public Object log(
    // note that there's no 
    // `ProceedingJoinPoint` because
    // we already know when to call the pointcut
    // (before aspect execution)
    // instead we provide a parameter 
    // with name that matches the value of
    // `returning` parameter of the advice
    // which gives the value returned
    // (and is optional)
    ProceedingJoinPoint joinPoint) throws Throwable{
        logger.info("Logging Aspect: calling intercepted method");
        Object returnedValue = joinPoint.proceed();
        logger.info("Logging Aspect: Method executed and returned " + returnedValue);
        return returnedValue;
    }

}
