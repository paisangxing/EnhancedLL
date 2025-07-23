package com.example.multi_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigB {

    @Bean
    public ComponentB componentB() {
        return new ComponentB();
    }
} 