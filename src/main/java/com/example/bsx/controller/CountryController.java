package com.example.bsx.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.Country;

@RestController
public class CountryController {

    @GetMapping("/france")
    public Country france() {
        Country france = Country.of("france", 67);
        return france;
    }

    @GetMapping ("/all")
    public List<Country> all() {
        Country france = Country.of("france", 67);
        Country england = Country.of("england", 112);
        Country spain = Country.of("spain", 73);
        return List.of(france, england, spain);
    }

}
