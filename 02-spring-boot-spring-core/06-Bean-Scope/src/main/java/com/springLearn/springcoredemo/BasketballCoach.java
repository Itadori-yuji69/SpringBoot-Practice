package com.springLearn.springcoredemo;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class BasketballCoach implements  Coach{

     public BasketballCoach()
     {
         System.out.println("Basketball Contructor Called");
     }
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-  BASKETBALl)";
    }
}
