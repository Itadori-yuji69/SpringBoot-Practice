package com.springLearn.springcoredemo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.springLearn.springcoredemo.Coach;

@RestController
public class DemoController {

    private Coach myCoach;
    private  Coach anotherCoach;

    @Autowired
    public DemoController(@Qualifier("cricketCoach") Coach theCoach, @Qualifier("cricketCoach") Coach heCoach)
    {
        System.out.println("Gunjan Chauke sdvsdf :"+ getClass().getSimpleName());
        System.out.println("SINGLETON "+ (myCoach==anotherCoach));
        myCoach = theCoach;
        anotherCoach = heCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return  myCoach.getdailyWorkout() ;
    }

    @GetMapping("Check")
    public  String check(){ return   " Hola amigos" +(myCoach==anotherCoach); }

}
