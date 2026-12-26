package com.example.bsx.controller;

//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
// now all methods are rest endpoints
// (all are @ResponseBody)
public class HelloController {
    
    // a Rest endpoint
    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }
    // another Rest endpoint
    @GetMapping("/ciao")
    public String ciao() {
        return "ciao";
    }
}
