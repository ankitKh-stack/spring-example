package com.example.autowired.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(appConfig.class);

        Employee employee = (Employee) context.getBean("employee");
        Manager manager = (Manager) context.getBean("manager");

        System.out.println(employee.toString());
        System.out.println(manager.toString());
    }
}
