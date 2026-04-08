package GiorgiaFormicola.U5_W1_D2.runners;

import GiorgiaFormicola.U5_W1_D2.entities.Menu;
import GiorgiaFormicola.U5_W1_D2.entities.Table;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PizzeriaRunner implements CommandLineRunner {
    private final Menu menu;
    private final List<Table> tablesList;

    public PizzeriaRunner(Menu menu, List<Table> tablesList) {
        this.menu = menu;
        this.tablesList = tablesList;
    }

    @Override
    public void run(String... args) throws Exception {
        menu.print();
        tablesList.forEach(table -> System.out.println(table));
    }
}
