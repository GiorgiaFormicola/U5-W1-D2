package GiorgiaFormicola.U5_W1_D2;

import GiorgiaFormicola.U5_W1_D2.entities.Menu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class U5W1D2Application {

    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(U5W1D2Application.class, args);
        /*AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(U5W1D2Application.class);*/
        Menu menu = context.getBean(Menu.class);
        menu.print();
    }

}
