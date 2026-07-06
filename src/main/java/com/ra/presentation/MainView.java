package com.ra.presentation;

import java.util.Scanner;

public class MainView {
    public void mainMenu () {

        Scanner sc = new Scanner(System.in);

        ProductView productView = new ProductView();
        CustomerView customerView = new CustomerView();
        InvoiceView invoiceView = new InvoiceView();

        while (true) {
            System.out.println("============= HỆ THỐNG QUẢN LÝ CỬA HÀNG ĐIỆN THOẠI =============");
            System.out.println("1. Quản lý Điện thoại (Sản phẩm) ");
            System.out.println("2. Quản lý khách hàng");
            System.out.println("3. Quản lý Thông tin Mua bán (Hóa đơn) ");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        productView.productMenu();
                        break;
                    case 2:
                        customerView.customerMenu();
                        break;
                    case 3:
                        invoiceView.invoiceMenu();
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình.");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}
