package co.istad.assingmentsring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class BrownCoffeeConfig {

    @Bean
    public BrownCoffee coffee1() {
        return new BrownCoffee(
                001,
                "Messi",
                "Ice Latte",
                "Sweet",
                3.0,
                "Thankkk NaRong Songha",
                true
        );
    }

    @Bean
    public BrownCoffee coffee2() {
        return new BrownCoffee(
                002,
                "Ronaldo",
                "Cappuccino",
                "Strong",
                4.0,
                "Welcome to brownCafe",
                true
        );
    }

    @Bean
    public BrownCoffee coffee3() {
        return new BrownCoffee(
                003,
                "Neymar",
                "Americano",
                "Bitter",
                5.0,
                "HengHeng 168",
                false
        );
    }

    @Bean
    public ArrayList<BrownCoffee> coffeeList() {

        ArrayList<BrownCoffee> coffees = new ArrayList<>();

        coffees.add(coffee1());
        coffees.add(coffee2());
        coffees.add(coffee3());

        return coffees;
    }
}