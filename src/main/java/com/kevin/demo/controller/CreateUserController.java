package com.kevin.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.kevin.demo.model.UserEntity;
import com.kevin.demo.repository.UserRepository;

@Controller
public class CreateUserController {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping("/create-user")
    public String showRegistrationPage() {
        return "create-user";
    }

    @PostMapping("/create-user")
    public String registerUser(UserEntity user) {
        // IMPORTANT: Encrypt the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "redirect:/login?success"; // Redirect to login after signup
    }
}
