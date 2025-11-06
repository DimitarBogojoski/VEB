package mk.ukim.finki.wp.lab.model;


import lombok.Data;
import lombok.Getter;

import java.util.List;
@Data
@Getter
public class Chef {
     int id;
     String firstName;
     String lastName;
     String bio;
     List<Dish> dishes;

    public Chef(int id, String firstName, String lastName, String bio, List<Dish> dishes) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.dishes = dishes;
    }
}
