package br.com.etecia.epictask.controller;

import br.com.etecia.epictask.model.FoodItem;
import br.com.etecia.epictask.repository.FoodItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alimentos")
public class FoodController {

    private final FoodItemRepository repo;

    public FoodController(FoodItemRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("foodItems", repo.findAll());
        return "food-list";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("foodItem", new FoodItem());
        return "food-form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute FoodItem foodItem) {
        repo.save(foodItem);
        return "redirect:/alimentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        FoodItem item = repo.findById(id).orElseThrow();
        model.addAttribute("foodItem", item);
        return "food-form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/alimentos";
    }
}
