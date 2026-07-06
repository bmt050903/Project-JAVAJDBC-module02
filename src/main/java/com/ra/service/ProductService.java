package com.ra.service;

import com.ra.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();

    Product findById(int id);

    boolean addProduct(Product product);

    boolean updateProduct(Product product);

    boolean deleteProduct(int id);

    List<Product> findByBrand(String brand);

    List<Product> findByPriceRange(Double minPrice, Double maxPrice);

    List<Product> findAvailableProducts(String keyword);
}
