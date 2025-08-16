package com.app.eCommerce.services;

import com.app.eCommerce.models.Product;

import java.util.List;

public interface ProductServices {
    public List<Product> getAllProducts();

    public List<Product> getProductByCategory(int categoryId);
}
