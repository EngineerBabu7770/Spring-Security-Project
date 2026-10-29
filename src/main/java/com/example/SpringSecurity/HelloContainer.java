package com.example.SpringSecurity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContainer {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user")
    public String sayHelloToUser(){
        return "hello, user";
    }

    @GetMapping("/admin")
    public String sayHelloToAdmin(){
        return "hello, admin";
    }
}