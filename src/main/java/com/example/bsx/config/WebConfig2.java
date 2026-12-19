package com.example.bsx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.web.client.RestTemplate;

@Configuration
@ComponentScan (
    basePackages = {
        "com.example.bsx.controller",
        "com.example.bsx.proxy"
    },
    useDefaultFilters = false,
    includeFilters = {
        @ComponentScan.Filter(
            type = FilterType.ASSIGNABLE_TYPE,
            classes = {
                com.example.bsx.controller.PaymentsController2.class,
                com.example.bsx.proxy.PaymentsProxy.class
            }
        )
    }
)
public class WebConfig2 {
    @Bean
    RestTemplate rest() {
        return new RestTemplate();
    }
    
}
