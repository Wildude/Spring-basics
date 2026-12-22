package com.example.bsx.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan (
    basePackages =  
    {
        "com.example.bsx.controller",
        "com.example.bsx.repository",
        "com.example.bsx.service"
    },
    useDefaultFilters = false,
    includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = { 
            com.example.bsx.controller.AccountController.class,
            com.example.bsx.repository.AccountRepository.class,
            com.example.bsx.service.TransferService.class
        }
    )
)
public class WebConfig {
    
}
