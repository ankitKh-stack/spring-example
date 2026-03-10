package self.example.com.autowire.Constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    static void main(String[] args) {
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("autowireByConstructorSelf.xml");

        car myCar = (car) applicationContext.getBean("myCar");

        myCar.displayDetails();
    }

}
