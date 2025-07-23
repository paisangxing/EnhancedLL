package com.example.bean_example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfigWithBean {

    @Bean
    public BeanComponent myBeanComponent() {
        // 在这里，我们可以执行复杂的创建逻辑。
        // 例如，可以从配置文件读取 "message"，或者根据不同环境创建不同的实例。
        // 这里为了简单，我们直接硬编码。
        return new BeanComponent("Hello from @Bean method!");
    }
} 