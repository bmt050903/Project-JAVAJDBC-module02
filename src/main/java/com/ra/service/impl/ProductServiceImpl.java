package com.ra.service.impl;

import com.ra.model.entity.Product;
import com.ra.repository.ProductRepository;
import com.ra.repository.impl.ProductRepositoryImpl;
import com.ra.service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository = new ProductRepositoryImpl();

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(int id) {
        return productRepository.findById(id);
    }

    @Override
    public boolean addProduct(Product product) {
        if (!validate(product)) {
            return false;
        }
        return productRepository.save(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        if (!validate(product)) {
            return false;
        }
        return productRepository.update(product);
    }

    @Override
    public boolean deleteProduct(int id) {
        return productRepository.delete(id);
    }

    @Override
    public List<Product> findByBrand(String brand) {
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getBrand()
                        .toLowerCase()
                        .contains(brand.toLowerCase()))
                .toList();
    }

    @Override
    public List<Product> findByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getPrice() >= minPrice
                        && product.getPrice() <= maxPrice)
                .toList();
    }

    @Override
    public List<Product> findAvailableProducts(String keyword) {
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getName()
                        .toLowerCase()
                        .contains(keyword.toLowerCase())
                        && product.getStock() > 0)
                .toList();
    }

    public boolean validate(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            System.out.println("Tên sản phẩm không được để trống.");
            return false;
        }

        if (product.getBrand() == null || product.getBrand().trim().isEmpty()) {
            System.out.println("Hãng sản xuất không được để trống.");
            return false;
        }

        if (product.getPrice() <= 0) {
            System.out.println("Giá sản phẩm phải lớn hơn 0.");
            return false;
        }

        if (product.getStock() < 0) {
            System.out.println("Số lượng tồn kho không hợp lệ.");
            return false;
        }

        return true;
    }
}