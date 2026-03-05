package com.naduni.first_self_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class FirstSelfProjectApplication {

    public static void main(String[] args) {

        SpringApplication.run(FirstSelfProjectApplication.class, args);
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello World";
    }

}
