package com.example.import_example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ImportExample {

    public static void main(String[] args) {
        // 1. 使用 AppConfigWithImport 作为配置类来创建 Spring 应用上下文
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfigWithImport.class);

        // 2. 从上下文中获取 ImportedComponent 的 bean
        // 注意：即使 ImportedComponent.java 没有 @Component 注解，它也被成功注册了。
        ImportedComponent importedComponent = context.getBean(ImportedComponent.class);

        // 3. 调用 bean 的方法
        importedComponent.message();

        // 4. 关闭上下文
        context.close();
    }
} 