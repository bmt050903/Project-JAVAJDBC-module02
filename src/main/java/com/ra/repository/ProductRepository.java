package com.ra.repository;

import com.ra.model.entity.Product;

import java.util.List;

public interface ProductRepository {

    // Hiển thị danh sách sản phẩm
    List<Product> findAll();

    // Tìm sản phẩm theo ID
    Product findById(int id);

    // Thêm sản phẩm
    boolean save(Product product);

    // Cập nhật sản phẩm
    boolean update(Product product);

    // Xóa sản phẩm
    boolean delete(int id);
}