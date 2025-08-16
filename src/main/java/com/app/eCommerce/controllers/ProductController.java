package com.app.eCommerce.controllers;

import com.app.eCommerce.models.Product;
import com.app.eCommerce.services.ProductServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductServicesImpl productServices;

    @GetMapping
    public List<Product> getAllProducts(){
        return productServices.getAllProducts();
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> getProductByCategory(@PathVariable int categoryId){
        return productServices.getProductByCategory(categoryId);
    }
}
