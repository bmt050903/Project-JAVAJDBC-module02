package com.ra.repository.impl;

import com.ra.config.DBConnection;
import com.ra.model.entity.Customer;
import com.ra.repository.CustomerRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {

    // Hiển thị danh sách khách hàng
    @Override
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM customer ORDER BY id");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setPassword(rs.getString("password"));
                customer.setRole(rs.getString("role"));
                customer.setAddress(rs.getString("address"));

                customers.add(customer);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return customers;
    }

    //Thêm
    @Override
    public boolean save(Customer customer) {
        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO customer (name, phone, email, password, role, address) " + "VALUES (?, ?, ?, ?, ?, ?)");

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPassword());
            ps.setString(5, customer.getRole());
            ps.setString(6, customer.getAddress());

            boolean result = ps.executeUpdate() > 0;
            DBConnection.closeConnection(conn);
            return result;

        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    //Sửa
    @Override
    public boolean update(Customer customer) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE customer SET name = ?, phone = ?, email = ?, password = ?, role = ?, address = ? WHERE id = ?");

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPassword());
            ps.setString(5, customer.getRole());
            ps.setString(6, customer.getAddress());
            ps.setInt(7, customer.getId());

            boolean result = ps.executeUpdate() > 0;
            DBConnection.closeConnection(conn);
            return result;

        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    //Xóa
    @Override
    public boolean delete(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM customer WHERE id = ?");

            ps.setInt(1, id);
            boolean result = ps.executeUpdate() > 0;
            DBConnection.closeConnection(conn);
            return result;

        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }


    @Override
    public Customer findByid(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM customer WHERE id = ?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setPassword(rs.getString("password"));
                customer.setRole(rs.getString("role"));
                customer.setAddress(rs.getString("address"));

                return customer;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Customer login(String email, String password) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM customer WHERE email = ? AND password = ? AND role = 'ADMIN'");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setPassword(rs.getString("password"));
                customer.setRole(rs.getString("role"));
                customer.setAddress(rs.getString("address"));

                DBConnection.closeConnection(conn);
                return customer;
            }
            DBConnection.closeConnection(conn);

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
