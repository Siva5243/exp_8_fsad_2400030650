package com.example.productsearch.repository;

import com.example.productsearch.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface productRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);


    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> getAllProductsSortedByPrice();

   
    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> getProductsAbovePrice(double price);

    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getProductsByCategoryJPQL(String category);
}