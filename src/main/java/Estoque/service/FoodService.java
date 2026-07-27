package Estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Estoque.model.Food;
import Estoque.repository.FoodRepository;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }
    //listar
    public List<Food> getAll() {return foodRepository.findAll();}
    //criar
    public Food save(Food food) {return foodRepository.save(food);}
    // delete
    public void delete(Long id) {foodRepository.deleteById(id);}

}
