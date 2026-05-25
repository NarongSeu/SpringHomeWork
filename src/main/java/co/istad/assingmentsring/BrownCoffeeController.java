package co.istad.assingmentsring;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class BrownCoffeeController {

    private final ArrayList<BrownCoffee> coffeeList;

    public BrownCoffeeController(ArrayList<BrownCoffee> coffeeList) {
        this.coffeeList = coffeeList;
    }

    @GetMapping("/api/coffees")
    public ArrayList<BrownCoffee> getCoffees() {

        return coffeeList;
    }
}


