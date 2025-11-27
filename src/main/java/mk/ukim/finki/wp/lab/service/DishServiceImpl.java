package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class DishServiceImpl implements DishService
{
    private final DishRepository dishRepository;
    private static Long idCounter = 6L;
    public DishServiceImpl(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }


    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }

    @Override
    public Dish findById(Long id){
        return dishRepository.findById(id).orElseThrow(() -> new RuntimeException("Dish not found"));
    }

    @Override
    public Dish create(String dishId, String name, String cuisine, int preparationTime,int like){
        return dishRepository.save(new Dish(name,dishId,cuisine,preparationTime,idCounter++,like));
    }

    @Override
    public Dish update(Long id, String dishId, String name, String cuisine, int preparationTime,int like){
        dishRepository.deleteById(id);
        Dish d=new Dish(name,dishId,cuisine,preparationTime,id,like);
        return dishRepository.save(d);
    }

    @Override
    public void delete(Long id){
        dishRepository.deleteById(id);
    }

    @Override
    public void addLike(Long id){
        Dish d=dishRepository.findById(id).orElseThrow(() -> new RuntimeException("Dish not found"));
        d.ADDLIKE();
    }
}
