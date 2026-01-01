package com.springLearn.springcoredemo.Config;

import com.springLearn.springcoredemo.Coach;
import com.springLearn.springcoredemo.SwimCoacj;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic")
    public Coach SwimCoacj()
    {
        return new SwimCoacj();
    }
}
