package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class HelloController {
    
    // a Rest endpoint
    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "hello";
    }
    // another Rest endpoint
    @GetMapping("/ciao")
    @ResponseBody
    public String ciao() {
        return "ciao";
    }
}
