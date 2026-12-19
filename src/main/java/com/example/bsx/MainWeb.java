package com.example.bsx;

import java.util.logging.Logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.example.bsx.config.WebConfig;

@SpringBootApplication(scanBasePackages = "null")
@Import (WebConfig.class)
public class MainWeb {
    private static Logger logger = Logger.getLogger(Main.class.getName());
    public static void main(String[] args){
        logger.info(" Main method started: ");
        SpringApplication app = new SpringApplication(MainWeb.class);
        app.setAdditionalProfiles("PaymentService");
        app.run(args);
    }
}
