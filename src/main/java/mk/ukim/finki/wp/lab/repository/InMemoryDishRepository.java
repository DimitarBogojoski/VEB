package mk.ukim.finki.wp.lab.repository;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class InMemoryDishRepository implements DishRepository{
    @Override
    public List<Dish> findAll() {
        return DataHolder.dishes;
    }

    @Override
    public Optional<Dish> findByDishId(String dishId) {
        return DataHolder.dishes.stream().filter(dish -> Objects.equals(dish.getDishId(), dishId)).findFirst();
    }
}
