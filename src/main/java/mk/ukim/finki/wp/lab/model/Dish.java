package mk.ukim.finki.wp.lab.model;

import lombok.Data;
import lombok.Getter;
@Data
@Getter
public class Dish {
    String dishId;
    String name;
    String cuisine;
    int preparationTime;

    public Dish(String name, String dishId, String cuisine, int preparationTime) {
        this.name = name;
        this.dishId = dishId;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }
}
