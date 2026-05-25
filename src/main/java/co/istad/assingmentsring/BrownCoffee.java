package co.istad.assingmentsring;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
@Scope("prototype")
public class BrownCoffee {

    private Integer coffeeId;
    private String nameOfCustomer;
    private String coffeeCode;
    private String coffeeName;
    private Double coffeePrice;
    private String coffeeDescription;
    private boolean isAvailable;
}