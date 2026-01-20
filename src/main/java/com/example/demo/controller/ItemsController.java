package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ItemsController {

    @GetMapping("/beverages")
    public List<String> getBeverages() {
        return List.of(
                "Coffee",
                "Tea",
                "Juice",
                "Water"
        );
    }
}
