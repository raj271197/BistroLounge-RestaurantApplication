package com.bistro.lounge.controller;

import com.bistro.lounge.model.Dish;
import com.bistro.lounge.service.DishService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/dishes")
public class AdminDishController {

    private final DishService dishService;

    public AdminDishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "admin/dishes";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "admin/dish-form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("dish") Dish dish, BindingResult result) {
        if (result.hasErrors()) {
            return "admin/dish-form";
        }
        dishService.save(dish);
        return "redirect:/admin/dishes";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Dish dish = dishService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid dish id"));
        model.addAttribute("dish", dish);
        return "admin/dish-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("dish") Dish dish, BindingResult result) {
        if (result.hasErrors()) {
            return "admin/dish-form";
        }
        dish.setId(id);
        dishService.save(dish);
        return "redirect:/admin/dishes";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        dishService.deleteById(id);
        return "redirect:/admin/dishes";
    }
}
