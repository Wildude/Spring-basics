package com.example.bsx.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.bsx.model.Product;
import com.example.bsx.service.ProductService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ProductController {
    // final construct autowire
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService = productService;
    }
    // use-case 1
    @GetMapping("/products")
    public String viewProducts(Model model) {
        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products.html";
    }

    // use-case 2
    @PostMapping("/products")
    public String addProduct(
        Product p,
        Model model
    ){
        productService.addProduct(p);
        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products.html";
    }
}
