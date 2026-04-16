package org.example.hw4.controller;

import org.example.hw4.dto.RestaurantDTO;
import org.example.hw4.model.Restaurant;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/restaurant")
@SessionAttributes("restaurantDTO")
public class RestaurantController {

    private List<Restaurant> restaurantList = new ArrayList<>();

    // Khởi tạo DTO
    @ModelAttribute("restaurantDTO")
    public RestaurantDTO initDTO() {
        return new RestaurantDTO();
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("list", restaurantList);
        return "list";
    }

    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("restaurantDTO") RestaurantDTO dto) {
        return "redirect:/restaurant/step2";
    }


    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("restaurantDTO") RestaurantDTO dto) {
        return "redirect:/restaurant/step3";
    }

    @GetMapping("/step3")
    public String step3() {
        return "step3";
    }

    @PostMapping("/complete")
    public String complete(
            @ModelAttribute("restaurantDTO") RestaurantDTO dto,
            SessionStatus status
    ) {

        // map DTO -> Model
        Restaurant r = new Restaurant(
                dto.getFullName(),
                dto.getEmail(),
                dto.getShopName(),
                dto.getDescription()
        );

        restaurantList.add(r);

        status.setComplete();

        return "redirect:/restaurant/list";
    }
}