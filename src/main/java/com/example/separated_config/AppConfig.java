package com.example.separated_config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.separated_config")
public class AppConfig {
    // 这个类现在是纯粹的配置类。
    // 它可以包含 @Bean 方法等，但没有 main 启动逻辑。
} 