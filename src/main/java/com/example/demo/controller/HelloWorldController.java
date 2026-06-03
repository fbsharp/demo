package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloWorldController {
    
    @GetMapping("/hello")
    public ResponseEntity<String> getMethodName() {
        return new ResponseEntity<String>("Olá mundo", HttpStatus.OK);
    }
    
}
