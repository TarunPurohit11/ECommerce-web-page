package com.app.eCommerce.controllers;


import com.app.eCommerce.models.Category;
import com.app.eCommerce.services.CategoryServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin("http://localhost:5173")
public class CategoryController {

    @Autowired
    private CategoryServicesImpl categoryServices;

    @GetMapping
    public List<Category> getAllCategories(){
        return categoryServices.getAllCategories();
    }
}
