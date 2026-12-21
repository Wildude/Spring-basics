package com.example.bsx.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan (
    basePackages =  
    {
        "com.example.bsx.controller",
        "com.example.bsx.repository"
    },
    useDefaultFilters = false,
    includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = { 
            com.example.bsx.controller.PurchaseController.class,
            com.example.bsx.repository.PurchaseRepository.class
        }
    )
)
public class WebConfig {
    
}
