package mk.ukim.finki.wp.lab.web.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class DishController {
    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/dishes")
    public String getDishesPage(@RequestParam(required = false)String error, Model model){
        if(error!=null&&!error.isEmpty()){
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }
        model.addAttribute("dishes",dishService.listDishes());

        return "listDishes";
    }

    @PostMapping("/dishes/add")
    public String saveDish(@RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime){
        dishService.create(dishId,name,cuisine,preparationTime,0);
        return "redirect:/dishes";
    }

    @PostMapping("/dishes/edit/{id}")
    public String editDish(@PathVariable Long id, @RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime,@RequestParam int like){
        dishService.update(id,dishId,name,cuisine,preparationTime,like);
        return "redirect:/dishes";
    }

    @GetMapping("/dishes/delete/{id}")
    public String deleteDish(@PathVariable Long id){
        dishService.delete(id);
        return "redirect:/dishes";
    }

    @GetMapping("/dishes/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model){
        try {
            model.addAttribute("dish",dishService.findById(id));
            model.addAttribute("formAction","/dishes/edit/"+id);
            return "dish-form";
        } catch (RuntimeException e) {
            return "redirect:/dishes?error=DishNotFound";
        }
    }

    @GetMapping("/dishes/like/{id}")
    public String AddLike(@PathVariable Long id, Model model){
        dishService.addLike(id);
        return "redirect:/dishes";
    }

    @GetMapping("/dishes/dish-form")
    public String getAddDishPage(Model model){
        model.addAttribute("dish",null);
        model.addAttribute("formAction","/dishes/add");
        return "dish-form";
    }

}
