
package com.example.smartmeal.controller;

import com.example.smartmeal.model.Meal;
import com.example.smartmeal.repository.MealRepository;
import com.example.smartmeal.repository.IngredientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MealController {

    private final MealRepository mealRepository;
    private final IngredientRepository ingredientRepository;

    public MealController(MealRepository mealRepository,
                          IngredientRepository ingredientRepository) {
        this.mealRepository = mealRepository;
        this.ingredientRepository = ingredientRepository;
    }

    @GetMapping("/meals")
    public String showMeals(Model model) {
        model.addAttribute("meals", mealRepository.findAll());
        return "meals";
    }

    @GetMapping("/meals/new")
    public String newMeal(Model model) {
        model.addAttribute("meal", new Meal());
        model.addAttribute("ingredients", ingredientRepository.findAll());
        return "meal-form";
    }

    @PostMapping("/meals")
    public String saveMeal(@ModelAttribute Meal meal,
                           @RequestParam(required = false) java.util.List<Long> ingredients) {

        if (ingredients != null) {
            meal.setIngredients(ingredientRepository.findAllById(ingredients));
        }

        mealRepository.save(meal);
        return "redirect:/meals";
    }

    @GetMapping("/meals/delete/{id}")
    public String deleteMeal(@PathVariable Long id) {
        mealRepository.deleteById(id);
        return "redirect:/meals";
    }
}
