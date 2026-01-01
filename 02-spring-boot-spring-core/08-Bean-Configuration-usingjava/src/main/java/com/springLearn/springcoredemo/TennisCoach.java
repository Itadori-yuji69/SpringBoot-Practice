package com.springLearn.springcoredemo;


import org.springframework.stereotype.Component;

@Component
public class TennisCoach  implements  Coach{

    public  TennisCoach()
    {
        System.out.println("Tennis Coach Contrustor");
    }
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees  TennisCoach :-)";
    }
}
