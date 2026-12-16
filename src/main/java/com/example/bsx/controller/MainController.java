package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.bsx.service.LoggedUserManagementService;

@Controller
public class MainController {
    // autowire as final construct
    // injects the session-scoped bean
    private LoggedUserManagementService loggedUserManagementService;
    
    public MainController(LoggedUserManagementService loggedUserManagementService) {
        this.loggedUserManagementService = loggedUserManagementService;
    }
    // called from main webpage
    // has logout option which will take to 
    // login webpage
    // also checks if there's a user in 
    // session-scoped bean
    // which will fail login otherwise
    @GetMapping ("/main")
    public String home(
        @RequestParam (required = false) String logout,
        Model model
    )
    {
        // if logout is clicked, 
        // remove the username 
        // from the session-scoped bean
        if(logout != null)
        loggedUserManagementService.setUsername(null);    

        String username = loggedUserManagementService.getUsername();
        // if no username exists, redirect to login page
        if(username == null) {
            return "redirect:/";
        }
        // else add the username to thymeleaf attribute 
        // in the main webpage
        model.addAttribute("username", username);
        return "main.html";
    }
    
}
