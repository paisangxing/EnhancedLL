package com.example.bean_example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanExample {

    public static void main(String[] args) {
        // 1. 使用 AppConfigWithBean 作为配置类创建 Spring 上下文
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfigWithBean.class);

        // 2. 从上下文中获取 BeanComponent 的 bean
        // Spring 默认会使用 @Bean 方法名 "myBeanComponent" 作为 bean 的 ID。
        // 但如果类型唯一，我们也可以直接通过类型获取。
        BeanComponent bean = context.getBean(BeanComponent.class);

        // 3. 调用 bean 的方法
        bean.displayMessage();

        // 4. 关闭上下文
        context.close();
    }
} 