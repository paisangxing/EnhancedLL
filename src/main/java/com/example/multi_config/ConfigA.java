package com.example.multi_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigA {

    @Bean
    public ComponentA componentA() {
        return new ComponentA();
    }
} 