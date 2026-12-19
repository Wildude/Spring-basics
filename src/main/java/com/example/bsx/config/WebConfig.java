package com.example.bsx.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan (
    basePackages =  
    {
        "com.example.bsx.controller"
    },
    useDefaultFilters = false,
    includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = { 
            com.example.bsx.controller.PaymentsController.class
        }
    )
)
public class WebConfig {
    
}
