package com.FirstApp.springboot.demo.mycoolapp.rest;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    // expose "/" that return "Hello World"
    @GetMapping("/")
    public String sayHelloj(){
        return "Hello dev tools ";
    }

    @GetMapping("/workout")
    public  String getdailyWorkout()
    {
        return "you die";
    }

    @GetMapping("/DINNER")
    public  String dinner()
    {
        return "you live";
    }
}
