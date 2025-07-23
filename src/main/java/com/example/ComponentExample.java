package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example")
public class ComponentExample {

    public static void main(String[] args) {
        // 1. 创建一个基于注解的 Spring 应用上下文
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ComponentExample.class);

        // 2. 从上下文中获取 MyComponent 的 bean
        MyComponent myComponent = context.getBean(MyComponent.class);

        // 3. 调用 bean 的方法
        myComponent.hello();

        // 4. 关闭上下文
        context.close();
    }
} 