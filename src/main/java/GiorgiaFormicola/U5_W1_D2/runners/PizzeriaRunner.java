package GiorgiaFormicola.U5_W1_D2.runners;

import GiorgiaFormicola.U5_W1_D2.entities.Menu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PizzeriaRunner implements CommandLineRunner {
    private final Menu menu;

    public PizzeriaRunner(Menu menu) {
        this.menu = menu;
    }

    @Override
    public void run(String... args) throws Exception {
        menu.print();
    }
}
