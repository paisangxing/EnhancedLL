package com.example.no_config_example;

import org.springframework.stereotype.Component;

@Component
public class AnotherComponent {

    public void sayHi() {
        System.out.println("Hi from AnotherComponent! I was found without a @Configuration class.");
    }
} 