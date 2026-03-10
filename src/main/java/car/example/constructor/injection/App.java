package car.example.constructor.injection;

import car.example.bean.MyBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    static void main(String[] args) {
        ApplicationContext applicationContext =
                new ClassPathXmlApplicationContext("applicationConstructorInjection.xml");

        car myCar = (car) applicationContext.getBean("myCar");

        myCar.displayDetails();
    }

}
