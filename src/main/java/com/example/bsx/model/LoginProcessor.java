package com.example.bsx.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.example.bsx.service.LoggedUserManagementService;

@Component
@RequestScope
public class LoginProcessor {
    private String username;
    private String password;

    // autowire as final construct
    // inject session-scoped bean
    private LoggedUserManagementService loggedUserManagementService;

    public LoginProcessor(LoggedUserManagementService loggedUserManagementService) {
        this.loggedUserManagementService=loggedUserManagementService;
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
