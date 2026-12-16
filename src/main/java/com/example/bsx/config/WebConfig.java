package com.example.bsx.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan (basePackages = 
    {
        "com.example.bsx.controller",
    }
)
public class WebConfig {
    
}
