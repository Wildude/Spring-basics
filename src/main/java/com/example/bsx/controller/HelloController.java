package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class HelloController {
    
    // when "/home" path is accessed
    // home.html will be provided
    // it associates the method/action, 
    // (in this case "GET")
    // to an HTTP request path
    @RequestMapping("/home")
    public String home() {
        return "home.html";
    }
    
}
