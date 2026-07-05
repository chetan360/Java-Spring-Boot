package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Banana {
    @PostConstruct
    public void creatingBanana(){
        System.out.println("Banana creating");
    }

    public void eatBanana() {
        System.out.println("Eating banana");
    }

    @PreDestroy
    public void destroyBanana(){
        System.out.println("Banana destroyed");
    }
}
