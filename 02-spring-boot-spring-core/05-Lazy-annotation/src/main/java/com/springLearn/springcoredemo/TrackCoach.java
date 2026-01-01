package com.springLearn.springcoredemo;

import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements  Coach{

    public  TrackCoach()
    {
        System.out.println("Track Coach Contructor Called");
    }
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-) TRACKCOACH";
    }
}
