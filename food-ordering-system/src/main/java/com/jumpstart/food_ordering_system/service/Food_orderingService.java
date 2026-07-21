package com.jumpstart.food_ordering_system.service;
import com.jumpstart.food_ordering_system.dto.CreateCategoryDTO;
import com.jumpstart.food_ordering_system.dto.Food_categoriesDTO;
import com.jumpstart.food_ordering_system.entity.Food_categories;
import com.jumpstart.food_ordering_system.exception.CategoryNotFoundException;
import com.jumpstart.food_ordering_system.exception.GenericException;
import com.jumpstart.food_ordering_system.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.jumpstart.food_ordering_system.repository.Food_orderingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Food_orderingService {

    @Autowired
    private Food_orderingRepo food_repo;//Inject CategoryRepository

    public Food_categoriesDTO food_order(int id){

        if(food_repo.findById(id).isPresent()){ //check category of the given id

            Food_categories foodCategory = food_repo.findById(id).get();

            return  new Food_categoriesDTO( id, foodCategory.getName()); // return a new dto object with the id and name

        }
        else{
           throw new CategoryNotFoundException("Category of id " + id + " was not found");// return null if the id is not in the db
        }
    }

    public List<Food_categories> getAllCategories(){

            if (!food_repo.findAll().isEmpty()) {
                return food_repo.findAll();// List of all food categories
            } else {
                throw new GenericException("List of categories is empty"); // return null if the list is empty
            }

    }

    public boolean createCategory(CreateCategoryDTO categoryDTO){

       try{

           food_repo.save(new Food_categories(categoryDTO.getName()));
           return true;

       }
       catch (Exception e) {
           return false;
       }

    }
    public boolean deleteCategory(String id){

        try{

            food_repo.deleteById(Long.parseLong(id));
            return true;

        }
        catch (Exception e) {
            return false;
        }

    }


    public boolean updateCategory(String id, CreateCategoryDTO categoryDTO) {
        try {

            if (food_repo.findById(Integer.parseInt(id)).isPresent()) {

                Food_categories foodCategories = food_repo.findById(Integer.parseInt(id)).get();
                foodCategories.setName(categoryDTO.getName());
                food_repo.save(foodCategories);

                return true;
            }

            return false;// if the id does not exist

        } catch (Exception e) {

            return false;
        }
    }
}
