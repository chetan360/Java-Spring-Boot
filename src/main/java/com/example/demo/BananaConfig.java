package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class BananaConfig {
    // factory method
    @Bean
    @Scope("prototype")
    Banana getBanana() {
        return new Banana();
    }
}
