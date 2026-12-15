package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class HelloController {
    
    // uses a path variable to send data through HTTP request
    // thymeleaf template engine used
    @RequestMapping("/home/{color}")
    public String home(
        @PathVariable String color,
        Model page) {
        page.addAttribute("username", "Erika");
        page.addAttribute("color", color);
        return "home.html";
    }
    
}
