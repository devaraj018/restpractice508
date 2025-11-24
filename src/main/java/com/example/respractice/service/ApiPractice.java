package com.example.respractice.service;

import com.example.respractice.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface ApiPractice {
    String getHelloWorld();
    int sumOfTwoNums(int a,int b);
    String greetName(String name);
    User getUser(long id);
}
