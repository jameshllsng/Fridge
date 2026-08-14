package com.james.Fridge.service;

import com.james.Fridge.model.Food;
import com.james.Fridge.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    //List
    public List<Food> getAll(){return foodRepository.findAll();}
    //Create
    public Food save(Food food) {return foodRepository.save(food);}
    //Delete
    public void delete(Long id) {foodRepository.deleteById(id);}
}
