package com.example.respractice.controller;

import com.example.respractice.service.ApiPractice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @Autowired
    ApiPractice apiPractice;
    @GetMapping("/hello")
    public String hello() {
        return apiPractice.getHelloWorld();
    }

}
