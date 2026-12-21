package com.example.bsx.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import com.zaxxer.hikari.HikariDataSource;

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
    // defining a custom datasource bean
    // data injected from properties file
    @Value("${custom.datasource.url}")
    private String datasourceUrl;
    @Value("${custom.datasource.username}")
    private String datasourceUsername;
    @Value("${custom.datasource.password}")
    private String datasourcePassword;
    // defining a custom datasource bean
    @Bean
    public DataSource dataSource() {
    HikariDataSource dataSource =
        new HikariDataSource();
        dataSource.setJdbcUrl(datasourceUrl);
        dataSource.setUsername(datasourceUsername);
        dataSource.setPassword(datasourcePassword);
        dataSource.setConnectionTimeout(1000);
        return dataSource;
    }

}
