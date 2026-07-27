package Estoque.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Estoque.model.Food;

public interface FoodRepository extends JpaRepository<Food, Long > {

    


}
