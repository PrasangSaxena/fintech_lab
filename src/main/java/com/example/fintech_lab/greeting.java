package com.example.fintech_lab;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@Component
public class greeting {
    @GetMapping("/")
    public String index(){
        return "Greetings from MIt-FIS";}
    }


