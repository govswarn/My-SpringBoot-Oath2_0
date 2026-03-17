package com.spring.security.prac.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @GetMapping("/")
    public String defaultHomePage() {
        return "You have logged in successfully";
    }

    @GetMapping("/users")
    public String getDetails() {
        return "fetched the details successfully";
    }
}
