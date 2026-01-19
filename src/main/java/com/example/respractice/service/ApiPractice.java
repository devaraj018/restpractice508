package com.example.respractice.service;

import com.example.respractice.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface ApiPractice {
    String getHelloWorld();
    int sumOfTwoNums(int a,int b);
    String greetName(String name);
    User getUser(long id);
    boolean  deleteUserById(long id);
}
