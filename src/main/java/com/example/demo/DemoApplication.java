package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

//	@Autowired
//	Apple apple1, apple2;
//	@Autowired
//	Banana banana1, banana2;

	@Autowired
	DBService dbService;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		// using Stereotype Annotation
//		apple1.eatApple();
//		System.out.println("apple1: " + apple1.hashCode());
//		apple2.eatApple();
//		System.out.println("apple1: " + apple2.hashCode());
//		// using configuration (factory methods)
//		banana1.eatBanana();
//		System.out.println("banana1: " + banana1.hashCode());
//		banana2.eatBanana();
//		System.out.println("banana1: " + banana2.hashCode());

		System.out.println(dbService.getData());
	}
}
