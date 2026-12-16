package com.example.bsx.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.example.bsx.service.LoggedUserManagementService;
import com.example.bsx.service.LoginCountService;

@Component
@RequestScope
public class LoginProcessor {
    private String username;
    private String password;

    // autowire as final construct
    // inject session-scoped bean
    private LoggedUserManagementService loggedUserManagementService;

    // autowire as final construct
    // inject application-scoped bean
    private LoginCountService loginCountService;

    public LoginProcessor(LoggedUserManagementService loggedUserManagementService, 
        LoginCountService loginCountService
    ) {
        this.loggedUserManagementService=loggedUserManagementService;
        this.loginCountService = loginCountService;
    }
    
    public boolean login() {
        boolean loggedIn = false;
        if
        (
            username.equals("natalie") 
            &&
            password.equals("password")
        ){
            loggedUserManagementService.setUsername(username);
            loginCountService.increment();
            loggedIn = true;
        }
        return loggedIn;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    public String getUsername() {
        return this.username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public String getPassword() {
        return this.password;
    }
}
