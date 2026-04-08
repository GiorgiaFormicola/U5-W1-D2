package GiorgiaFormicola.U5_W1_D2.config;

import GiorgiaFormicola.U5_W1_D2.entities.Drink;
import GiorgiaFormicola.U5_W1_D2.entities.Menu;
import GiorgiaFormicola.U5_W1_D2.entities.Pizza;
import GiorgiaFormicola.U5_W1_D2.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ConfigClass {
    @Bean
    public Drink getLemonade() {
        return new Drink("lemonade", 128, 1.29, 0.33, 0);
    }

    @Bean
    public Drink getWater() {
        return new Drink("water", 0, 1.29, 0.5, 0);
    }

    @Bean
    public Drink getWine() {
        return new Drink("wine", 607, 7.49, 0.75, 13);
    }

    @Bean
    public Topping getTomato() {
        return new Topping("tomato", 20, 0);
    }

    @Bean
    public Topping getCheese() {
        return new Topping("cheese", 92, 0.69);
    }

    @Bean
    public Topping getHam() {
        return new Topping("ham", 35, 0.99);
    }

    @Bean
    public Topping getOnions() {
        return new Topping("onions", 22, 0.69);
    }

    @Bean
    public Topping getPineapple() {
        return new Topping("pineapple", 24, 0.79);
    }

    @Bean
    public Topping getSalami() {
        return new Topping("salami", 86, 0.99);
    }

    @Bean
    public List<Topping> getMargheritaToppings() {
        return new ArrayList<>(List.of(getTomato(), getCheese()));
    }

    @Bean
    public List<Topping> getHawaiianToppings() {
        List<Topping> toppingsList = new ArrayList<>(getMargheritaToppings());
        toppingsList.add(getHam());
        toppingsList.add(getPineapple());
        return toppingsList;
    }

    @Bean
    public List<Topping> getSalamiToppings() {
        List<Topping> toppingsList = new ArrayList<>(getMargheritaToppings());
        toppingsList.add(getSalami());
        return toppingsList;
    }

    @Bean
    public Pizza getMargheritaPizza() {
        return new Pizza(1104, 4.99, getMargheritaToppings());
    }

    @Bean
    public Pizza getHawaiianPizza() {
        return new Pizza(1024, 6.49, getHawaiianToppings());
    }

    @Bean
    public Pizza getSalamiPizza() {
        return new Pizza(1160, 5.99, getSalamiToppings());
    }

    @Bean
    public Menu getMenu(List<Pizza> pizzasList, List<Topping> toppingsList, List<Drink> drinkList) {
        return new Menu(pizzasList, toppingsList, drinkList);
    }
}
