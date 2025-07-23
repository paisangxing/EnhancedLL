package com.example.service_example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.service_example")
public class ServiceExample {

    public static void main(String[] args) {
        // 1. 创建 Spring 应用上下文
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ServiceExample.class);

        // 2. 从上下文中获取 MyDependentComponent 的 bean
        // 注意：我们不需要手动创建 MyService，Spring 已经自动注入了它。
        MyDependentComponent dependentComponent = context.getBean(MyDependentComponent.class);

        // 3. 调用方法，验证依赖注入是否成功
        dependentComponent.displayGreeting();

        // 4. 关闭上下文
        context.close();
    }
} 