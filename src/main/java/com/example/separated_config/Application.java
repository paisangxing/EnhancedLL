package com.example.separated_config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {
        System.out.println("Application starting...");

        // 1. 创建应用上下文，并明确指定 AppConfig.class 作为配置源
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Spring context initialized.");

        // 2. 从上下文中获取 bean
        SeparatedComponent component = context.getBean(SeparatedComponent.class);

        // 3. 调用业务方法
        component.doWork();

        // 4. 关闭上下文
        context.close();
        System.out.println("Application finished.");
    }
} 