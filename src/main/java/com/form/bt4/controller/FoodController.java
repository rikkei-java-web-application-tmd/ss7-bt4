package com.form.bt4.controller;

import com.form.bt4.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes redirect
    ) {

        if (file.isEmpty()) {
            redirect.addFlashAttribute("error", "Chưa chọn file!");
            return "redirect:/merchant/food/add";
        }

        if (food.getPrice() < 0) {
            redirect.addFlashAttribute("error", "Giá phải >= 0!");
            return "redirect:/merchant/food/add";
        }

        try {
            String original = file.getOriginalFilename();
            String ext = original.substring(original.lastIndexOf("."));

            String newFileName = System.currentTimeMillis() + ext;

            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + newFileName;
            file.transferTo(new File(filePath));

            food.setImagePath(filePath);
            foodList.add(food);

            redirect.addFlashAttribute("success", "Thêm thành công!");

        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Upload lỗi!");
        }

        return "redirect:/merchant/food/detail";
    }

    @GetMapping("/detail")
    public String showDetail(Model model) {
        model.addAttribute("foods", foodList);
        return "food-detail";
    }
}