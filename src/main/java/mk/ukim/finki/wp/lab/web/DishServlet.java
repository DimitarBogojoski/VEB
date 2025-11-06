package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import mk.ukim.finki.wp.lab.service.DishServiceImpl;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebApplication;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.*;

@Component
@ServletComponentScan
@WebServlet(name = "DishServlet",urlPatterns = "/dish")
public class DishServlet extends HttpServlet {
    private final DishService dishService;
    private final ChefService chefService;
    private final TemplateEngine templateEngine;

    public DishServlet(DishService dishService, ChefService chefService, TemplateEngine templateEngine) {
        this.dishService = dishService;
        this.chefService = chefService;
        this.templateEngine = templateEngine;
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long chefId=Long.parseLong(req.getParameter("chefId"));
        HttpSession http = req.getSession(true);
        LinkedList<Chef> chefs = (LinkedList<Chef>)http.getAttribute("chefs");
        if(chefs == null){
            chefs=new LinkedList<>();
        }
        Chef chef=chefService.findById(chefId);
        List<Dish> dishes= dishService.listDishes();
        String name= chef.getFirstName();
        chefs.removeIf(c->c.getId()==chefId);

        chefs.add(chef);
        while (chefs.size()>3){
            chefs.removeLast();
        }

        http.setAttribute("chefs",chefs);
        IWebExchange webExchange= JakartaServletWebApplication.buildApplication(getServletContext()).buildExchange(req,resp);
        WebContext context=new WebContext(webExchange);
        context.setVariable("chef",chef);
        context.setVariable("dishes",dishes);
        context.setVariable("chefs",chefs);
        req.setAttribute("chef",chef);
        req.setAttribute("dishes",dishes);
        templateEngine.process("dishesList",context,resp.getWriter());
    }

}
