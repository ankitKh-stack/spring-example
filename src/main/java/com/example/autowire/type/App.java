package com.example.autowire.type;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    static void main(String[] args) {
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("autowireByType.xml");

        car myCar = (car) applicationContext.getBean("myCar");

        myCar.displayDetails();
    }

}
