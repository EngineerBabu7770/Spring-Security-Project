package com.example.SpringSecurity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContainer {

    @GetMapping("/user")
    public String sayHelloToUser(){
        return "hello, user";
    }

    @GetMapping("/admin")
    public String sayHelloToAdmin(){
        return "hello, admin";
    }
}