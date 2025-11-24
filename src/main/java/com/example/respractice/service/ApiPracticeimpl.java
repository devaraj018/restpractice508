package com.example.respractice.service;

import com.example.respractice.repository.UserRepository;
import com.example.respractice.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class  ApiPracticeimpl  implements ApiPractice{

    @Autowired
    UserRepository userRepository;
    @Override
    public String getHelloWorld() {
        return "Hello World! and I'm Deva , I Need to work hard";
    }

    @Override
    public int sumOfTwoNums(int a,int b) {
        return a+b;
    }

    @Override
    public String greetName(String name) {
        return "Hello "+name+",I'm Devaraj BTW,How are you, I hope you doing great";
    }

    @Override
    public User getUser(long id) {
        return userRepository.findById(id).orElse(null);
    }
}
