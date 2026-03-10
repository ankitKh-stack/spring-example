package com.com.loose.springCoupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class looseCouplingExample {

   public static void main(String[] args) {
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("looseCoupleToSpring.xml");

        userManager userManager = (userManager) applicationContext.getBean("userManager");

        System.out.println(userManager.getUserDetails());

    }



}
