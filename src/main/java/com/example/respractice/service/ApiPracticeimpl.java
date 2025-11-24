package com.example.respractice.service;

import org.springframework.stereotype.Service;

@Service
public class  ApiPracticeimpl  implements ApiPractice{

    @Override
    public String getHelloWorld() {
        return "Hello World! and I'm Deva";
    }

    @Override
    public int sumOfTwoNums(int a,int b) {
        return a+b;
    }

    @Override
    public String greetName(String name) {
        return "Hello "+name+",I'm Devaraj BTW,How are you, I hope you doing great";
    }
}
