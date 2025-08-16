package com.app.eCommerce.config;

import com.app.eCommerce.models.Category;
import com.app.eCommerce.models.Product;
import com.app.eCommerce.repositories.CategoryRepository;
import com.app.eCommerce.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public void run(String... args) throws Exception {
            productRepository.deleteAll();
            categoryRepository.deleteAll();

            //Create Category
        Category electronics = new Category();
        electronics.setName("Electronics");

        Category clothing = new Category();
        clothing.setName("Clothing");

        Category homeAndKitchen = new Category();
        homeAndKitchen.setName("HomeAndKitchen");

        categoryRepository.saveAll(Arrays.asList(electronics,clothing,homeAndKitchen));

        //Create Products
        Product phone = new Product();
        phone.setName("SmartPhone");
        phone.setDescription("Best in the segment");
        phone.setImageUrl("https://placehold.co/600x400");
        phone.setPrice(20000d);
        phone.setCategory(electronics);

        Product laptops = new Product();
        laptops.setName("Laptop");
        laptops.setDescription("Best in the segment");
        laptops.setImageUrl("https://placehold.co/600x400");
        laptops.setPrice(50000d);
        laptops.setCategory(electronics);

        Product shirt = new Product();
        shirt.setName("Clothing");
        shirt.setDescription("Comfortable");
        shirt.setImageUrl("https://placehold.co/600x400");
        shirt.setPrice(500d);
        shirt.setCategory(clothing);


        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("For Juices and more");
        blender.setImageUrl("https://placehold.co/600x400");
        blender.setPrice(2000d);
        blender.setCategory(homeAndKitchen);


        productRepository.saveAll(Arrays.asList(phone,laptops,shirt,blender));

    }
}
