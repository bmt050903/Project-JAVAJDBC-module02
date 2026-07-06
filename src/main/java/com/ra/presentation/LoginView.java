package com.ra.presentation;

import com.ra.Main;
import com.ra.model.entity.Customer;
import com.ra.service.CustomerService;
import com.ra.service.impl.CustomerServiceImpl;

import java.util.Scanner;

public class LoginView {
    private final CustomerService customerService = new CustomerServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void loginMenu() {
        while (true) {
            System.out.println("========== HỆ THỐNG QUẢN LÝ ==========");
            System.out.println("1. Đăng nhập");
            System.out.println("2. Đăng ký");
            System.out.println("3. Thoát");
            System.out.println("=====================================");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        login();
                        break;
                    case 2:
                        register();
                        break;
                    case 3:
                        System.out.println("Đã thoát chương trình.");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            }catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // Đăng nhập
    public void login() {
        while (true) {
            System.out.println("Nhập email: ");
            String email = sc.nextLine();
            System.out.println("Nhập mật khẩu: ");
            String password = sc.nextLine();

            if (email.trim().isEmpty() || password.trim().isEmpty()) {
                System.out.println("Email và mật khẩu không được để trống.");
                continue;
            }

            Customer customer = customerService.login(email, password);

            if (customer != null) {
                System.out.println("Đăng nhập thành công! Chào mừng " + customer.getName());
                new MainView().mainMenu();

                return;
            }

            System.out.println("Tài khoản không có quyền truy cập hệ thống quản lý.");
        }
    }

    // Đăng ký
    public void register() {
        try {
            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            while (name.trim().isEmpty()) {
                System.out.println("Không được để trống.");
                System.out.print("Nhập tên: ");
                name = sc.nextLine();
            }

            System.out.print("Nhập số điện thoại: ");
            String phone = sc.nextLine();

            System.out.print("Nhập email: ");
            String email = sc.nextLine();

            while (email.trim().isEmpty()) {
                System.out.println("Không được để trống.");
                System.out.print("Nhập email: ");
                email = sc.nextLine();
            }

            System.out.print("Nhập mật khẩu: ");
            String password = sc.nextLine();

            while (password.trim().isEmpty()) {
                System.out.println("Không được để trống.");
                System.out.print("Nhập mật khẩu: ");
                password = sc.nextLine();
            }

            System.out.print("Nhập địa chỉ: ");
            String address = sc.nextLine();

            Customer customer = new Customer(0, name, phone, email, password, "CUSTOMER", address);
            if (customerService.addCustomer(customer)) {
                System.out.println("Đăng ký thành công!");
            } else {
                System.out.println("Đăng ký thất bại.");
            }
        }catch (Exception e) {
            System.out.println("Đăng ký thất bại: " + e.getMessage());
        }
    }
}

