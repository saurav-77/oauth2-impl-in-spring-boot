package me.saurav.learnoauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Home {

    @GetMapping("/")    
    public String home() {
        return "welcome to home";
    }
}
