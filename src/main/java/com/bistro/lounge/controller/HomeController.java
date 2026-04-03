package com.bistro.lounge.controller;

import com.bistro.lounge.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final DishService dishService;

    public HomeController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/menu")
    public String menu(@RequestParam(name = "q", required = false) String keyword, Model model) {
        model.addAttribute("dishes", dishService.searchDishes(keyword));
        model.addAttribute("keyword", keyword);
        return "menu";
    }
}
