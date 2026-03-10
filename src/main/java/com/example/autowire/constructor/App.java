package com.example.autowire.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    static void main(String[] args) {
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("autowireByConstructor.xml");

        car myCar = (car) applicationContext.getBean("myCar");

        myCar.displayDetails();
    }

}
