package com.example.bsx.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// aspect class
@Component 
@Aspect 
public class LoggingAspect {
    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    // advice annotation
    // the expression language is called
    // "aspectj pointcut language"
    //
    @Around ("execution(* com.example.bsx.service.*.*(..))")
    public void log(
    // `ProceedingJoinPoint` represents
    //  the intercepted method
    ProceedingJoinPoint joinPoint) throws Throwable {
        logger.info("Method will execute");    
        // ( this throws an exception )
        // ( which should be handled )
        // tells to delegate to the actual method
        joinPoint.proceed(); 
        logger.info("Method executed");
    }
    
}
