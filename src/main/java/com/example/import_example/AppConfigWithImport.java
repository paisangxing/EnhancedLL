package com.example.import_example;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(ImportedComponent.class)
public class AppConfigWithImport {
    // 这个配置类可以是空的，它的主要作用就是通过 @Import 注解来引入其他的组件。
} 