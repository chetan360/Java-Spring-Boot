package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


// Stereotype Annotation
@Component
public class Apple {
    //after creating
    @PostConstruct
    public void creatingApple() {
        System.out.println("Creating Apple");
    }

    public void eatApple() {
        System.out.println("I am Eating an Apple");
    }

    //before destroy
    @PreDestroy
    public void appleDestroid() {
        System.out.println("Apple Destroid..");
    }
}
