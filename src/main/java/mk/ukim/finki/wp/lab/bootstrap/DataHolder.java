package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();
    @PostConstruct
    public void init(){
        dishes.add(new Dish("Russian salad","1","Macedonia",30,1L,0));
        dishes.add(new Dish("Spaghetti carbonara","2","Italy",30,2L,0));
        dishes.add(new Dish("Susi","3","Japan",45,3L,0));
        dishes.add(new Dish("Taco","4","Mexico",25,4L,0));
        dishes.add(new Dish("Chicken fingers","5","American",15,5L,0));

        chefs.add(new Chef(1,"Filip","Rusev","Zravo, jas sum od gradot radisani i vozam opel zemen na staro. :)",new ArrayList<>(List.of(dishes.get(0),dishes.get(2)))));
        chefs.add(new Chef(2,"Milan","Bornarov","Zdravo, jas sum programer no zaluben sum vo gotvenje",new ArrayList<>(List.of(dishes.get(1),dishes.get(3)))));
        chefs.add(new Chef(3,"Elena","Simonova","Zdravo, rabotam kako pastry chef vo lokalnata slatkara",new ArrayList<>(List.of(dishes.get(4),dishes.get(2)))));
        chefs.add(new Chef(4,"Nikola","Gjorgovski","Glaven gotvac vo eden skopski restoran",new ArrayList<>(List.of(dishes.get(3),dishes.get(0)))));
        chefs.add(new Chef(5,"Ana","Koncevska","Se fokusira na zdrava ishrana i vegeterijanski obroci",new ArrayList<>(List.of(dishes.get(4),dishes.get(1)))));
    }
}
