package com.example.bsx.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@EnableFeignClients (
    basePackages = "com.example.bsx.proxy"
)
@ComponentScan (
    basePackages = {
        "com.example.bsx.controller"
    },
    useDefaultFilters = false,
    includeFilters = {
        @ComponentScan.Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = {
                com.example.bsx.controller.PaymentsController2.class
            }
        )
    }
)
public class WebConfig2 {
    
}
