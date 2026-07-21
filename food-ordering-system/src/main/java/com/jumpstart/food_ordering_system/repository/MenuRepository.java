package com.jumpstart.food_ordering_system.repository;

import com.jumpstart.food_ordering_system.entity.Food_categories;
import com.jumpstart.food_ordering_system.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MenuRepository extends JpaRepository<Menu, Long> {

    Optional<Menu> findById(String name);
    Optional<Menu> findById(int id);
    List<Menu> findByCategory_id(int category_id);

}

