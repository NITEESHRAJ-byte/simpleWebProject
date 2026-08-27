package com.telusko.simpleWebApplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    //these three annotations are needed , so that it returns only the data not body
    @RequestMapping("/")
    //@ResponseBody can be used only if we used controller annotation instead of RestController
    public String greet(){
        return "Welcome to my first Spring web project";
    }

    @RequestMapping("/about")
    public String about(){
        return "I dont just learn , I build";
    }
}
