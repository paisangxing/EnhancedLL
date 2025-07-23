package com.example.no_config_example;

import org.springframework.context.annotation.ComponentScan;

// 注意：这个类没有 @Configuration 注解！
// 它只是一个普通的类，恰好带了 @ComponentScan 注解。
@ComponentScan(basePackages = "com.example.no_config_example")
public class ScannerClass {
} 