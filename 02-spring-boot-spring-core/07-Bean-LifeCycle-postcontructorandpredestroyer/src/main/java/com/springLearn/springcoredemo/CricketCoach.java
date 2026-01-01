package com.springLearn.springcoredemo;

import com.springLearn.springcoredemo.Coach;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    public  CricketCoach()
    {
        System.out.println("Cricket Coach Contructor");
    }

    //init method
    @PostConstruct
    public void domyStartupStuff()
    {
        System.out.println("Customm Bean StartUpp");
    }

    //destroy method

    @PreDestroy
    public void cleanUpmystuff() {
        System.out.println("CUSTOM Bean Destroyer");
    }

    @Override
    public String getdailyWorkout() {
        return "Practice fast bowling for 15 minutees :-)  CricketCoach";
    }
}
