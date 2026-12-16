package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.bsx.service.LoggedUserManagementService;
import com.example.bsx.service.LoginCountService;

@Controller
public class MainController {
    // autowire as final construct
    // injects the session-scoped bean
    private LoggedUserManagementService loggedUserManagementService;
    
    // autowire as final construct
    // inject application-scoped bean
    private LoginCountService loginCountService;

    public MainController(
        LoggedUserManagementService loggedUserManagementService, 
        LoginCountService loginCountService
    ) {
        this.loggedUserManagementService = loggedUserManagementService;
        this.loginCountService = loginCountService;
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
        // else add the thymeleaf attributes
        // (username and loginCount/number)
        // in the main webpage
        Integer loginCount = loginCountService.getCount();
        model.addAttribute("username", username);
        model.addAttribute("loginCount", loginCount);
        return "main.html";
    }
    
}
