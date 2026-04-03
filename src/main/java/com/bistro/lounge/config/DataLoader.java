package com.bistro.lounge.config;

import com.bistro.lounge.model.Dish;
import com.bistro.lounge.service.DishService;
import com.bistro.lounge.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(DishService dishService, UserService userService) {
        return args -> {
            if (dishService.getAllDishes().isEmpty()) {
                dishService.save(Dish.builder()
                        .name("Bistro Special Sizzler")
                        .category("Main Course")
                        .price(new BigDecimal("19.99"))
                        .description("Signature mixed grill platter served on a hot sizzler plate.")
                        .available(true)
                        .build());

                dishService.save(Dish.builder()
                        .name("Golden Butter Chicken")
                        .category("Main Course")
                        .price(new BigDecimal("17.49"))
                        .description("Creamy tomato gravy with tender chicken, finished with butter.")
                        .available(true)
                        .build());

                dishService.save(Dish.builder()
                        .name("Black & Gold Paneer Tikka")
                        .category("Starter")
                        .price(new BigDecimal("11.99"))
                        .description("Char-grilled paneer with smoky spices and a hint of lime.")
                        .available(true)
                        .build());

                dishService.save(Dish.builder()
                        .name("Royal Gulab Jamun")
                        .category("Dessert")
                        .price(new BigDecimal("6.49"))
                        .description("Soft milk dumplings soaked in saffron cardamom syrup.")
                        .available(true)
                        .build());
            }

            if (userService.findByUsername("admin").isEmpty()) {
                userService.saveAdmin("admin", "admin123");
            }
            if (userService.findByUsername("user").isEmpty()) {
                userService.registerUser("user", "user123");
            }
        };
    }
}
