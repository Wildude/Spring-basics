package com.example.bsx;

import java.util.logging.Logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.example.bsx.config.WebConfig2;

@SpringBootApplication(scanBasePackages = "null")
@Import(WebConfig2.class)
public class MainWeb2 {
    private static Logger logger = Logger.getLogger(MainWeb2.class.getName());

    public static void main(String[] args){
        logger.info("Main2 started: ");   
        SpringApplication.run(MainWeb2.class, args);
    }
}
