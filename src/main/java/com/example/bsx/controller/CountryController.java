package com.example.bsx.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bsx.model.Country;

@RestController
public class CountryController {

    @GetMapping("/france")
    // uses response entity (provided by spring)
    // which is a class that models (and thus customizes)
    // HTTP response (response body, status and headers)
    public ResponseEntity<Country> france() {
        Country france = Country.of("france", 67);
        return ResponseEntity
        .status(HttpStatus.ACCEPTED)
        .header("Continent", "Europe")
        .header("Capital", "Paris")
        .header("favorite food", "Cheese and wine")
        .body(france)
        ;
    }

    @GetMapping ("/all")
    public List<Country> all() {
        Country france = Country.of("france", 67);
        Country england = Country.of("england", 112);
        Country spain = Country.of("spain", 73);
        return List.of(france, england, spain);
    }

}
