package com.bistro.lounge.controller;

import com.bistro.lounge.model.AppUser;
import com.bistro.lounge.service.UserService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("registrationForm") RegistrationForm form,
                                      BindingResult bindingResult,
                                      Model model) {
        if (form.getUsername() == null || form.getUsername().isBlank()) {
            bindingResult.rejectValue("username", "username.blank", "Username is required");
        }
        if (form.getPassword() == null || form.getPassword().isBlank()) {
            bindingResult.rejectValue("password", "password.blank", "Password is required");
        }
        if (bindingResult.hasErrors()) {
            return "register";
        }

        if (userService.findByUsername(form.getUsername()).isPresent()) {
            bindingResult.rejectValue("username", "username.exists", "Username already exists");
            return "register";
        }

        userService.registerUser(form.getUsername(), form.getPassword());
        model.addAttribute("success", true);
        return "login";
    }

    public static class RegistrationForm {
        @NotBlank
        private String username;
        @NotBlank
        private String password;

        public String getUsername() {
            return username;
        }
        public void setUsername(String username) {
            this.username = username;
        }
        public String getPassword() {
            return password;
        }
        public void setPassword(String password) {
            this.password = password;
        }
    }
}
