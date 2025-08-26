package com.rahul.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class homePageController {
    @GetMapping("/")
    public String getWelcome(){
        return "This is Welcome page.";
    }

    @GetMapping("/home")
    public String getUser(){
        return "This is home page by bypassing security.";
    }
}
