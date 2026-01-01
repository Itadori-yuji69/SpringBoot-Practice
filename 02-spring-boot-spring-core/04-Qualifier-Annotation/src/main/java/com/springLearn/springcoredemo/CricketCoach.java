package com.springLearn.springcoredemo;

import com.springLearn.springcoredemo.Coach;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-)  CricketCoach";
    }
}
