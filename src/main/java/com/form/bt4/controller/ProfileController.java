package com.form.bt4.controller;

import com.form.bt4.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/merchant")
public class ProfileController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("profile") RestaurantProfile profile) {

        System.out.println("Tên: " + profile.getName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());

        return "success";
    }
}
