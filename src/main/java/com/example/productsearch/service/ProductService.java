package com.example.productsearch.service;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private productRepository repo;

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> getByPriceRange(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    public List<Product> getSortedProducts() {
        return repo.getAllProductsSortedByPrice();
    }

    public List<Product> getExpensiveProducts(double price) {
        return repo.getProductsAbovePrice(price);
    }
}