package com.ra.repository;

import com.ra.model.entity.Customer;

import java.util.List;

public interface CustomerRepository {
    // Hiển thị danh sách khách hàng
    List<Customer> findAll();

    //Thêm
    boolean save(Customer customer);

    //Cập nhật
    boolean update(Customer customer);

    //Xóa
    boolean delete(int id);

    Customer findByid(int id);

    //đăng nhập
    Customer login(String username, String password);
}
