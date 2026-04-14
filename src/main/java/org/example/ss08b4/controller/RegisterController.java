package org.example.ss08b4.controller;

import jakarta.validation.Valid;

import org.example.ss08b4.dto.RegisterDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        return "register";
    }

    @PostMapping("/register")
    public String submit(@Valid @ModelAttribute("registerDTO") RegisterDTO dto,
                         BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        System.out.println("Register success: " + dto.getUsername());
        return "success";
    }
}