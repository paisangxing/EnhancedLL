package com.example.separated_config;

import org.springframework.stereotype.Component;

@Component
public class SeparatedComponent {

    public void doWork() {
        System.out.println("SeparatedComponent is doing its work!");
    }
} 