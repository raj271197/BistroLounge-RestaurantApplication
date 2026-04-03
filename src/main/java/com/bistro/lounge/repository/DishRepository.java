package com.bistro.lounge.repository;

import com.bistro.lounge.model.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {

    List<Dish> findByNameContainingIgnoreCase(String name);
}
