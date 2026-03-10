package self.example.com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class app {

    static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationBookTest.xml");

        book book = (book) context.getBean("book");

        book.showBookInfo();
    }

}
