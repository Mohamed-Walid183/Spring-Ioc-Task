package Spring;
import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main2 {
    public static void main(String[] args) {


        ApplicationContext container =new ClassPathXmlApplicationContext("applicationContext.xml");

        Scanner sc = new Scanner(System.in);
        double value = sc.nextDouble();

        Circle circle = container.getBean("circle", Circle.class);
       Square square = container.getBean("square", Square.class);

        circle.setSide(value);
       square.setSide(value);

        circle.printArea();
        square.printArea();


    }
}
