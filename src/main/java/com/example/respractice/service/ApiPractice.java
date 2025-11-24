package com.example.respractice.service;

import org.springframework.stereotype.Service;

@Service
public interface ApiPractice {
    String getHelloWorld();
    int sumOfTwoNums(int a,int b);
    String greetName(String name);
}
