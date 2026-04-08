package GiorgiaFormicola.U5_W1_D2.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class Pizza extends MenuItem {
    private List<Topping> toppingsList;

    public Pizza(int calories, double price, List<Topping> toppingsList) {
        this.toppingsList = toppingsList;
        super(calories, price);
        String pizzaFlavour = this.getPizzaFlavour();
        this.setName(pizzaFlavour);
    }

    public void addTopping(Topping topping) {
        toppingsList.add(topping);
    }

    public String getPizzaFlavour() {
        if (toppingsList.stream().anyMatch(topping -> topping.getName().equals("salami")))
            return "Salami Pizza";
        if (toppingsList.stream().anyMatch(topping -> topping.getName().equals("ham")) && toppingsList.stream().anyMatch(topping -> topping.getName().equals("pineapple")))
            return "Hawaiian Pizza";
        else
            return "Pizza Margherita";
    }

    protected String getPizzaToppingsString() {
        return toppingsList.stream().map(MenuItem::getName).collect(Collectors.joining(", "));
    }

    ;

    @Override
    protected String getTitleString() {
        return super.getTitleString() + " (" + getPizzaToppingsString() + ")";
    }

    @Override
    public String toString() {
        return "Pizza { " +
                super.toString() +
                ", toppingsList=" + toppingsList +
                '}';
    }
}
