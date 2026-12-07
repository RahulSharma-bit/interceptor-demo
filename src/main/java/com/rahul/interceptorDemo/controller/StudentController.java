package com.rahul.interceptorDemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("interceptor")
public class StudentController {

    @PostMapping("/createStudent")
    public ResponseEntity<String> createStudent() {
        System.out.println("create student controller called....");
        return new ResponseEntity<>("Student Created", HttpStatus.OK);
    }

}
