package GiorgiaFormicola.U5_W1_D2.entities;

import GiorgiaFormicola.U5_W1_D2.enums.OrderState;
import GiorgiaFormicola.U5_W1_D2.enums.TableState;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalTime;
import java.util.List;


@Getter
@Setter
@ToString
public class Order {
    private static int ordersCounter = 0;
    private int number;
    private int covers;
    private Table table;
    private LocalTime captureTime;
    private List<MenuItem> orderList;
    private OrderState orderState;

    public Order(int covers, Table table, List<MenuItem> orderList) {
        if (table.getState().equals(TableState.FILLED))
            throw new RuntimeException("Impossible to assign the order to the desired table. Table already filled.");
        if (covers > table.getMaxCovers())
            throw new RuntimeException("Impossible to assign the order to the desired table. Table maximum number of covers lower than " + covers + ".");
        else {
            ordersCounter++;
            this.number = ordersCounter;
            this.covers = covers;
            this.table = table;
            this.captureTime = LocalTime.now();
            this.orderList = orderList;
            this.orderState = OrderState.PENDING;
        }
    }

    public double getPricesSum() {
        return orderList.stream().mapToDouble(MenuItem::getPrice).sum();
    }

    public double getTotalAmount(double coverCharge) {
        double total = getPricesSum() + coverCharge * covers;
        BigDecimal bd = new BigDecimal(total);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

}
