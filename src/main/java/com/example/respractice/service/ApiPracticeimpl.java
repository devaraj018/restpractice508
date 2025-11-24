package com.example.respractice.service;

import org.springframework.stereotype.Service;

@Service
public class  ApiPracticeimpl  implements ApiPractice{

    @Override
    public String getHelloWorld() {
        return "Hello World! and I'm Deva";
    }
}
