package com.example.multi_config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MultiConfigExample {

    public static void main(String[] args) {
        // 1. 同时加载 ConfigA 和 ConfigB
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ConfigA.class, ConfigB.class);

        // 2. 从统一的上下文中获取由不同配置类定义的 bean
        ComponentA a = context.getBean(ComponentA.class);
        ComponentB b = context.getBean(ComponentB.class);

        // 3. 验证两个 bean 都已成功加载
        System.out.println("Successfully retrieved beans from merged context.");
        a.doSomething();
        b.doSomethingElse();

        // 4. 关闭上下文
        context.close();
    }
} 