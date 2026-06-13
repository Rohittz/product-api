package com.hkcs.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/*
    This is the starting point of the entire application.

    @SpringBootApplication does 3 things at once:
      1. @Configuration     - marks this as a config class
      2. @ComponentScan     - tells Spring to scan this package for @Service, @Controller etc.
      3. @EnableAutoConfiguration - Spring figures out what to configure automatically
         (like: "oh you have MongoDB dependency? let me set that up")

    @EnableMongoAuditing - this enables the "auto timestamp" feature.
    So whenever you save something to MongoDB, the createdAt and updatedAt
    fields get filled automatically. Without this, they'd stay null.
*/
@SpringBootApplication
@EnableMongoAuditing
public class ProductApiApplication {

    public static void main(String[] args) {
        // This one line boots up the entire Spring application
        SpringApplication.run(ProductApiApplication.class, args);
        System.out.println("App is running! Go to http://localhost:8080");
    }
}
