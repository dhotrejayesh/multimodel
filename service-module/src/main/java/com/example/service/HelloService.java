package com.example.service;



import org.springframework.stereotype.Service;

import com.example.common.AppConstants;

@Service
public class HelloService {

    public String greet(String name) {
        return AppConstants.APP_NAME + " says Hello, " + name + "!";
    }
}
