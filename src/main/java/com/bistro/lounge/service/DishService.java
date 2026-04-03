package com.bistro.lounge.service;

import com.bistro.lounge.model.Dish;
import com.bistro.lounge.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    public List<Dish> searchDishes(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return dishRepository.findAll();
        }
        return dishRepository.findByNameContainingIgnoreCase(keyword);
    }

    public Dish save(Dish dish) {
        return dishRepository.save(dish);
    }

    public Optional<Dish> findById(Long id) {
        return dishRepository.findById(id);
    }

    public void deleteById(Long id) {
        dishRepository.deleteById(id);
    }
}
