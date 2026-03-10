package com.example.autowire.name2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    // This was a Self-Imposed Excercise

    static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("autowireByName2.xml");

        phones phones1 = (phones) context.getBean("phone");

        phones1.DisplayDetails();
    }

    //jpt

}
