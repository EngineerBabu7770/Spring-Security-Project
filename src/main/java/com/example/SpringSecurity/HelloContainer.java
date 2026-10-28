package com.example.SpringSecurity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContainer {

    @GetMapping("/hello")
    public String sayHello(){
        return "hello";
    }
}
