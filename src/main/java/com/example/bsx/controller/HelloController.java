package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class HelloController {
    
    // uses a request parameter to send data to
    // thymeleaf template engine attributes
    @RequestMapping("/home")
    public String home(
        @RequestParam (defaultValue = "red") String color,
        @RequestParam (defaultValue = "Erika") String name,
        Model page) {
        page.addAttribute("username", name);
        page.addAttribute("color", color);
        return "home.html";
    }
    
}
