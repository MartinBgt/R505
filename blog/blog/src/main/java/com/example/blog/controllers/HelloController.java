package com.example.blog.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/bonjour")
    public String helloWorld() {
        return "Bonjour le monde !";
    }
}
