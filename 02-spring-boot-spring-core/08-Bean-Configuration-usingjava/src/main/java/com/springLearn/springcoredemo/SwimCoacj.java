package com.springLearn.springcoredemo;

public class SwimCoacj implements  Coach{


    public  SwimCoacj()
    {
        System.out.println("Swim Constructor");
    }
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-)  CricketCoach";
    }


}
