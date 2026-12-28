
package com.example.smartmeal.controller;

import com.example.smartmeal.model.Ingredient;
import com.example.smartmeal.repository.IngredientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IngredientController {

    private final IngredientRepository ingredientRepository;

    public IngredientController(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    @GetMapping("/ingredients")
    public String showIngredients(Model model) {
        model.addAttribute("ingredients", ingredientRepository.findAll());
        return "ingredients";
    }

    @GetMapping("/ingredients/new")
    public String newIngredient(Model model) {
        model.addAttribute("ingredient", new Ingredient());
        return "ingredient-form";
    }

    @PostMapping("/ingredients")
    public String saveIngredient(@ModelAttribute Ingredient ingredient) {
        ingredientRepository.save(ingredient);
        return "redirect:/ingredients";
    }

    @GetMapping("/ingredients/delete/{id}")
    public String deleteIngredient(@PathVariable Long id) {
        ingredientRepository.deleteById(id);
        return "redirect:/ingredients";
    }
}
