package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Chef;
import org.springframework.stereotype.Repository;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class InMemoryChefRepository implements ChefRepository {
    @Override
    public List<Chef> findAll() {
        return DataHolder.chefs;
    }

    @Override
    public Optional<Chef> findById(Long id) {
        return DataHolder.chefs.stream().filter(chef -> chef.getId() == id).findFirst();
    }

    @Override
    public Chef save(Chef chef) {
        if(DataHolder.chefs.stream().anyMatch(chefs -> chefs.getId() == chef.getId())) {
            DataHolder.chefs.remove(chef);
            DataHolder.chefs.add(chef);
            return chef;
        }
        else DataHolder.chefs.add(chef);
        return chef;
    }
}
