package com.example.respractice.controller;

import com.example.respractice.service.ApiPractice;
import com.example.respractice.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class MainController {

    @Autowired
    ApiPractice apiPractice;
    //1
    @GetMapping("/hello")
    public String hello() {
        return apiPractice.getHelloWorld();
    }

    //2
    @GetMapping("/add")
    public ResponseEntity<String>  sumOfTwoNums(@RequestParam int a,@RequestParam int b)
    {
        int res=apiPractice.sumOfTwoNums(a,b);
        return ResponseEntity.ok("Sum of a and b is equal to "+res);
    }

     //3
    @GetMapping("/hello/{name}")
    public ResponseEntity<String> greetName(@PathVariable String name)
    {
        return ResponseEntity.ok(apiPractice.greetName(name));
    }

    //4
    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id)
    {
        User user=apiPractice.getUser(id);
        return user!=null?ResponseEntity.ok(user): org.springframework.http.ResponseEntity.notFound().build();
    }
    //8.Create a DELETE /users/{id}
    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id)
    {
        boolean deleted=apiPractice.deleteUserById(id);
        return deleted?ResponseEntity.ok().build():ResponseEntity.notFound().build();
    }
}
