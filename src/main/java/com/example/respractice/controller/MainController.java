package com.example.respractice.controller;

import com.example.respractice.service.ApiPractice;
import com.example.respractice.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class MainController {

    @Autowired
    ApiPractice apiPractice;
    @GetMapping("/hello")
    public String hello() {
        return apiPractice.getHelloWorld();
    }

    @GetMapping("/add")
    public ResponseEntity<String>  sumOfTwoNums(@RequestParam int a,@RequestParam int b)
    {
        int res=apiPractice.sumOfTwoNums(a,b);
        return ResponseEntity.ok("Sum of a and b is equal to "+res);
    }

    @GetMapping("/hello/{name}")
    public ResponseEntity<String> greetName(@PathVariable String name)
    {
        return ResponseEntity.ok(apiPractice.greetName(name));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id)
    {
        User user=apiPractice.getUser(id);
        return user!=null?ResponseEntity.ok(user):ResponseEntity.notFound().build();
    }
}
