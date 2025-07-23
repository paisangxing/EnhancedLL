package com.example.bean_example;

// 这是一个普通的 Java 类，它完全不知道 Spring 的存在。
public class BeanComponent {

    private final String message;

    public BeanComponent(String message) {
        this.message = message;
    }

    public void displayMessage() {
        System.out.println("BeanComponent says: " + message);
    }
} 