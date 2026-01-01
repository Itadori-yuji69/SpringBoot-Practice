package com.springLearn.springcoredemo;

import com.springLearn.springcoredemo.Coach;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class CricketCoach implements Coach {

    public  CricketCoach()
    {
        System.out.println("Cricket Coach Contructor");
    }
    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-)  CricketCoach";
    }
}
