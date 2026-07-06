package com.ra.service.impl;

import com.ra.model.entity.Customer;
import com.ra.repository.CustomerRepository;
import com.ra.repository.impl.CustomerRepositoryImpl;
import com.ra.service.CustomerService;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository = new CustomerRepositoryImpl();

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer findByid(int id) {
        return customerRepository.findByid(id);
    }

    @Override
    public boolean addCustomer(Customer customer) {
        if (!validate(customer)) {
            return false;
        }
        return customerRepository.save(customer);
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        if (!validate(customer)) {
            return false;
        }
        return customerRepository.update(customer);
    }

    @Override
    public boolean deleteCustomer(int id) {
        return customerRepository.delete(id);
    }

    @Override
    public Customer login(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email không được để trống.");
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            System.out.println("Mật khẩu không được để trống.");
            return null;
        }

        return customerRepository.login(email, password);
    }

    public boolean validate(Customer customer) {
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            System.out.println("Tên khách hàng không được để trống.");
            return false;
        }

        if (customer.getPhone() == null || customer.getPhone().trim().isEmpty()) {
            System.out.println("Số điện thoại không được để trống.");
            return false;
        }

        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            System.out.println("Email không được để trống.");
            return false;
        }

        if (customer.getPassword() == null || customer.getPassword().trim().isEmpty()) {
            System.out.println("Mật khẩu không được để trống.");
            return false;
        }

        if (customer.getRole() == null || customer.getRole().trim().isEmpty()) {
            customer.setRole("CUSTOMER");
        }

        return true;
    }


}
