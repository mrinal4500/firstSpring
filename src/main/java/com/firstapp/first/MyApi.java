package com.firstapp.first;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyApi {
    @GetMapping("hello")
    public String Hello(){
        return "Hello api";
    }
}