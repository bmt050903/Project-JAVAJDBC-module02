package com.ra.presentation;

import com.ra.model.entity.Customer;
import com.ra.service.CustomerService;
import com.ra.service.impl.CustomerServiceImpl;

import java.util.List;
import java.util.Scanner;

public class CustomerView {
    private final CustomerService customerService = new CustomerServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    public void customerMenu() {
        while (true) {
            System.out.println("========== QUẢN LÝ KHÁCH HÀNG ==========");
            System.out.println("1. Xem danh sách khách hàng");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Cập nhật khách hàng");
            System.out.println("4. Xóa khách hàng");
            System.out.println("5. Quay về menu chính");
            System.out.println("=======================================");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        showCustomer();
                        break;
                    case 2:
                        addCustomer();
                        break;
                    case 3:
                        updateCustomer();
                        break;
                    case 4:
                        deleteCustomer();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            }catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    //Hiển thị danh sách khách hàng
    public void showCustomer() {
        List<Customer> customers = customerService.getCustomers();

        if (customers.isEmpty()) {
            System.out.println("Danh sách khách hàng trống!");
            return;
        }

        customers.forEach(System.out::println);
    }

    // Thêm khách hàng
    public void addCustomer() {
        try {
            System.out.print("Nhập tên khách hàng: ");
            String name = sc.nextLine();

            System.out.print("Nhập số điện thoại: ");
            String phone = sc.nextLine();

            System.out.print("Nhập email: ");
            String email = sc.nextLine();

            System.out.print("Nhập mật khẩu: ");
            String password = sc.nextLine();

            System.out.print("Nhập địa chỉ: ");
            String address = sc.nextLine();

            Customer customer = new Customer(0,name, phone, email, password,"CUSTOMER", address);

            if (customerService.addCustomer(customer)) {
                System.out.println("Thêm khách hàng thành công!");
            } else {
                System.out.println("Thêm khách hàng thất bại!");
            }

        }catch (Exception e) {
            System.out.println("Lỗi khi thêm khách hàng: " + e.getMessage());
        }
    }
    // Cập nhật khách hàng
    public void updateCustomer() {
        try {
            Customer oldCustomer;

            while (true) {
                System.out.println("Nhập ID khách hàng cần cập nhật: ");
                int id = Integer.parseInt(sc.nextLine());

                oldCustomer = customerService.findByid(id);
                if (oldCustomer == null) {
                    System.out.println("Không tìm thấy khách hàng với ID: " + id);
                } else {
                    break;
                }
            }

            System.out.println("Thông tin hiện tại:");
            System.out.println(oldCustomer);

            System.out.print("Nhập tên mới: ");
            String name = sc.nextLine();

            System.out.print("Nhập số điện thoại mới: ");
            String phone = sc.nextLine();

            System.out.print("Nhập email mới: ");
            String email = sc.nextLine();

            System.out.print("Nhập mật khẩu mới: ");
            String password = sc.nextLine();

            System.out.print("Nhập địa chỉ mới: ");
            String address = sc.nextLine();

            Customer customer = new Customer(oldCustomer.getId(), name, phone, email, password, oldCustomer.getRole(), address);

            if (customerService.updateCustomer(customer)) {
                System.out.println("Cập nhật khách hàng thành công!");
            } else {
                System.out.println("Cập nhật khách hàng thất bại!");
            }

        }catch (Exception e) {
            System.out.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
        }
    }

    // Xóa khách hàng
    public void deleteCustomer() {
        try {
            System.out.println("Nhập id khách hàng cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            Customer customer = customerService.findByid(id);

            if (customer == null) {
                System.out.println("Không tìm thấy khách hàng với ID: " + id);
                return;
            }

            System.out.println(customer);

            System.out.println("Bạn có chắc chắn muốn xóa khách hàng này? (y/n): ");
            String confirmation = sc.nextLine();

            if (confirmation.equalsIgnoreCase("y")) {
                if (customerService.deleteCustomer(id)) {
                    System.out.println("Xóa khách hàng thành công!");
                } else {
                    System.out.println("Xóa khách hàng thất bại!");
                }
            } else {
                System.out.println("Hủy xóa khách hàng.");
            }

        }catch (Exception e) {
            System.out.println("Lỗi khi xóa khách hàng: " + e.getMessage());
        }
    }

}
