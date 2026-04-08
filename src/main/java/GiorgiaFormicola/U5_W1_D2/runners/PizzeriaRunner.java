package GiorgiaFormicola.U5_W1_D2.runners;

import GiorgiaFormicola.U5_W1_D2.entities.*;
import GiorgiaFormicola.U5_W1_D2.enums.TableState;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
public class PizzeriaRunner implements CommandLineRunner {
    private final Menu menu;
    private final List<Table> tablesList;
    private final Pizza getMargheritaPizza;
    private final Pizza getSalamiPizza;
    private final Drink getWater;
    private final Drink getLemonade;
    private final double coverCharge;

    public PizzeriaRunner(Menu menu, List<Table> tablesList, Pizza getMargheritaPizza, Pizza getSalamiPizza, Drink getWater, Drink getLemonade, double coverCharge) {
        this.menu = menu;
        this.tablesList = tablesList;
        this.getMargheritaPizza = getMargheritaPizza;
        this.getSalamiPizza = getSalamiPizza;
        this.getWater = getWater;
        this.getLemonade = getLemonade;
        this.coverCharge = coverCharge;
    }

    @Override
    public void run(String... args) throws Exception {
        menu.print();
        List<Table> availableTables = tablesList.stream().filter(table -> table.getMaxCovers() >= 5 && table.getState().equals(TableState.EMPTY)).sorted(Comparator.comparing(Table::getMaxCovers)).toList();
        if (availableTables.isEmpty()) System.out.println("No tables available for 5 people");
        else {
            Table assignedTable = availableTables.getFirst();
            List<MenuItem> ordersList = new ArrayList<>(List.of(getMargheritaPizza, getSalamiPizza, getWater, getLemonade));
            Order order = new Order(5, assignedTable, ordersList);
            System.out.println("ORDER NUMBER " + order.getNumber());
            System.out.println("Capture Time = " + order.getCaptureTime());
            System.out.println("Covers = " + order.getCovers());
            System.out.println("Table = " + order.getTable().getNumber());
            System.out.println("-".repeat(32) + " ORDER " + "-".repeat(31));
            System.out.println("ITEM" + " ".repeat(70 - "Item".length() - ("Calories    Price").length()) + "CALORIES    PRICE");
            order.getOrderList().forEach(MenuItem::printItem);
            System.out.println("-".repeat(32) + " BILL " + "-".repeat(32));
            System.out.println(" ".repeat(55) + "TOTAL = " + order.getPricesSum() + " $");
            System.out.println(" ".repeat(49) + "COVER FEE = " + order.getCovers() + " x " + coverCharge + " $");
            System.out.println(" ".repeat(43) + "TOTAL + COVER FEE = " + order.getTotalAmount(coverCharge) + " $");
        }
    }

}
