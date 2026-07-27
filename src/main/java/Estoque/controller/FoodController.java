package Estoque.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Estoque.model.Food;
import Estoque.service.FoodService;

@RestController
@RequestMapping("/food")
public class FoodController {
      private final FoodService foodService;

      public FoodController(Estoque.service.FoodService foodService) {
        this.foodService = foodService;
      }

    
      @GetMapping
      public List<Food> getAll() {return foodService.getAll();}

      @PostMapping
      public Food create(@RequestBody Food food){ return foodService.save(food);}

}
