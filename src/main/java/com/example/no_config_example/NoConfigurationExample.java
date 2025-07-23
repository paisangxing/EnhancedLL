package com.example.no_config_example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class NoConfigurationExample {

    public static void main(String[] args) {
        // 1. 我们把 ScannerClass.class 传给上下文。
        // Spring 会检查它上面的注解，发现了 @ComponentScan，然后执行扫描。
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ScannerClass.class);

        // 2. 尝试获取被扫描到的组件
        AnotherComponent component = context.getBean(AnotherComponent.class);

        // 3. 调用方法，验证是否成功
        component.sayHi();

        // 4. 关闭上下文
        context.close();
    }
} 