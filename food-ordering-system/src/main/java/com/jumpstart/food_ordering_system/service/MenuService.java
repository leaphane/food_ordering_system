package com.jumpstart.food_ordering_system.service;

import com.jumpstart.food_ordering_system.dto.MenuDto;
import com.jumpstart.food_ordering_system.entity.Menu;
import com.jumpstart.food_ordering_system.exception.CategoryNotFoundException;
import com.jumpstart.food_ordering_system.exception.DataIntegrityViolationException;
import com.jumpstart.food_ordering_system.repository.MenuRepository;
import com.jumpstart.food_ordering_system.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class MenuService {

    @Autowired
    private MenuRepository menuRepo;

    public Response<MenuDto> createMenu(MenuDto dto){

        if(menuRepo.findById(dto.getName()).isPresent()){

            throw new DataIntegrityViolationException("Name already exist");

        }
        menuRepo.save(new Menu(dto.getName(), dto.getDescription(), dto.getPrice(), dto.getImageUrl()));
        return Response.success("New menu created successfully", dto);
    }

    public Response<List<MenuDto>> getAllMenus(String category_id){

        List<MenuDto> allItemsList = new ArrayList<>();
        List<MenuDto> categoryList = new ArrayList<>();

        if(category_id == null){

            List<Menu> lstMenu = menuRepo.findAll();

            for(Menu item :lstMenu){

                allItemsList.add(new MenuDto(item.getName(), item.getDescription(), item.getPrice(), item.getImageUrl()));
            }
            return Response.success("All menus", allItemsList);
        }
        else {
            List<Menu> lstFilterMenu = menuRepo.findByCategory_id(Integer.parseInt(category_id));

            for(Menu item : lstFilterMenu){

                categoryList.add(new MenuDto(item.getName(), item.getDescription(), item.getPrice(), item.getImageUrl()));
            }
            return Response.success("All menus", categoryList);
        }
    }
    public Response<MenuDto> getMenuById(String id){

        if(menuRepo.findById(id).isPresent()){

            Menu menu = menuRepo.findById(Integer.parseInt(id)).get();
            return Response.success("Menu", new MenuDto(menu.getName(), menu.getDescription(), menu.getPrice(), menu.getImageUrl()));
        }
        throw new CategoryNotFoundException("Category of id " + id + " was not found");
    }
}
