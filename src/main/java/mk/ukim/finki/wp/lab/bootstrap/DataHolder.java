package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class DataHolder {
    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public DataHolder(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @PostConstruct
    public void init(){

        if(chefRepository.count()>0||dishRepository.count()>0){
            return;
        }
        Dish d1 = new Dish("Russian salad","1","Macedonia",30);
        Dish d2 = new Dish("Spaghetti carbonara","2","Italy",30);
        Dish d3 = new Dish("Sushi","3","Japan",45);
        Dish d4 = new Dish("Taco","4","Mexico",25);
        Dish d5 = new Dish("Chicken fingers","5","American",15);

        d1 = dishRepository.save(d1);
        d2 = dishRepository.save(d2);
        d3 = dishRepository.save(d3);
        d4 = dishRepository.save(d4);
        d5 = dishRepository.save(d5);

        // креирај готвачи
        Chef c1 = new Chef("Filip","Rusev",
                "Zdravo, jas sum od gradot Radisani...", new ArrayList<>());
        Chef c2 = new Chef("Milan","Bornarov",
                "Zdravo, jas sum programer no zaluben sum vo gotvenje", new ArrayList<>());
        Chef c3 = new Chef("Elena","Simonova",
                "Zdravo, rabotam kako pastry chef vo lokalnata slatkara", new ArrayList<>());
        Chef c4 = new Chef("Nikola","Gjorgovski",
                "Glaven gotvac vo eden skopski restoran", new ArrayList<>());
        Chef c5 = new Chef("Ana","Koncevska",
                "Se fokusira na zdrava ishrana i vegeterijanski obroci", new ArrayList<>());

        c1=chefRepository.save(c1);
        c2=chefRepository.save(c2);
        c3=chefRepository.save(c3);
        c4=chefRepository.save(c4);
        c5=chefRepository.save(c5);

        d1.setChef(c1);
        d3.setChef(c1);

        d2.setChef(c2);
        d4.setChef(c2);

        d5.setChef(c3);
        d3.setChef(c3); // пример, исти јадења кај различни

        d4.setChef(c4);
        d1.setChef(c4);

        d5.setChef(c5);
        d2.setChef(c5);

        dishRepository.saveAll(List.of(d1,d2,d3,d4,d5));
    }
}
