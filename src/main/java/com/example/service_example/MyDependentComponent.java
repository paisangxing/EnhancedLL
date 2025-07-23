package com.example.service_example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyDependentComponent {

    private final MyService myService;

    // 推荐使用构造器注入
    // 当 Spring 创建 MyDependentComponent 的实例时，它会发现构造器需要一个 MyService 类型的参数。
    // Spring 会自动从容器中查找 MyService 的 bean 并传递进来。
    @Autowired
    public MyDependentComponent(MyService myService) {
        this.myService = myService;
    }

    public void displayGreeting() {
        String greeting = myService.getGreeting();
        System.out.println("MyDependentComponent received: " + greeting);
    }
} 