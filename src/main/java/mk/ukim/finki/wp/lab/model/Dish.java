package mk.ukim.finki.wp.lab.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Dish {
    @EqualsAndHashCode.Include
    String dishId;
    String name;
    String cuisine;
    int preparationTime;
    private Long id;

    public Dish(String name, String dishId, String cuisine, int preparationTime, Long id) {
        this.name = name;
        this.dishId = dishId;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
        this.id = id;
    }
}
