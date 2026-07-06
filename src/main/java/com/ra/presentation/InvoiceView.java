package com.ra.presentation;

import com.ra.model.entity.Invoice;
import com.ra.model.entity.InvoiceDetail;
import com.ra.service.InvoiceService;
import com.ra.service.impl.InvoiceServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvoiceView {
    private final InvoiceService invoiceService = new InvoiceServiceImpl();
    private final Scanner sc = new Scanner(System.in);

    //Menu hóa đơn
    public void invoiceMenu() {
        while (true) {
            System.out.println("========== QUẢN LÝ HÓA ĐƠN ==========");
            System.out.println("1. Tạo hóa đơn bán hàng");
            System.out.println("2. Xem danh sách hóa đơn");
            System.out.println("3. Tìm kiếm hóa đơn");
            System.out.println("4. Thống kê doanh thu");
            System.out.println("5. Quay về menu chính");
            System.out.println("====================================");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        createInvoice();
                        break;
                    case 2:
                        showInvoice();
                        break;
                    case 3:
                        searchInvoice();
                        break;
                    case 4:
                        revenueStatisticsMenu();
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

    //tạo hóa đơn
    public void createInvoice() {
        try {
            System.out.print("Nhập ID khách hàng: ");
            int customerId = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập ID sản phẩm: ");
            int productId = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine());

            Invoice invoice = new Invoice();
            invoice.setCustomerId(customerId);

            InvoiceDetail detail = new InvoiceDetail();
            detail.setProductId(productId);
            detail.setQuantity(quantity);

            List<InvoiceDetail> invoiceDetails = new ArrayList<>();
            invoiceDetails.add(detail);

            if (invoiceService.createInvoice(invoice, invoiceDetails)) {
                System.out.println("Tạo hóa đơn thành công.");
            } else {
                System.out.println("Tạo hóa đơn thất bại.");
            }
        }catch (Exception e) {
            System.out.println("Lỗi khi tạo hóa đơn: " + e.getMessage());
        }
    }

    //Danh sách hóa đơn
    public void showInvoice() {
        List<Invoice> invoices = invoiceService.getInvoices();

        if (invoices.isEmpty()) {
            System.out.println("Danh sách hóa đơn trống.");
            return;
        }

        invoices.forEach(System.out::println);
    }

    //tìm kiếm
    public void searchInvoice() {
        while (true) {
            System.out.println("========== TÌM KIẾM HÓA ĐƠN ==========");
            System.out.println("1. Theo tên khách hàng");
            System.out.println("2. Theo ngày tạo");
            System.out.println("3. Quay lại");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                    case 2:
                        System.out.print("Nhập từ khóa: ");
                        String keyword = sc.nextLine();

                        List<Invoice> invoices = invoiceService.searchInvoices(keyword);

                        if (invoices.isEmpty()) {
                            System.out.println("Không tìm thấy hóa đơn.");
                        } else {
                            invoices.forEach(System.out::println);
                        }
                        break;

                    case 3:
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // Menu thống kê doanh thu
    public void revenueStatisticsMenu() {
        while (true) {
            System.out.println("========== THỐNG KÊ DOANH THU ==========");
            System.out.println("1. Thống kê theo ngày");
            System.out.println("2. Thống kê theo tháng");
            System.out.println("3. Thống kê theo năm");
            System.out.println("4. Quay về");
            System.out.println("=======================================");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        revenueByDay();
                        break;
                    case 2:
                        revenueByMonth();
                        break;
                    case 3:
                        revenueByYear();
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // thống kê ngày
    public void revenueByDay() {
        try {
            System.out.print("Nhập ngày (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            double revenue = invoiceService.getRevenueByDay(date);

            System.out.println("--------------------------------------");
            System.out.println("Doanh thu ngày " + date + ": " + revenue);
            System.out.println("--------------------------------------");

        } catch (Exception e) {
            System.out.println("Ngày không hợp lệ.");
        }
    }

    // Thống kê doanh thu theo tháng
    public void revenueByMonth() {
        try {
            System.out.print("Nhập tháng: ");
            int month = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập năm: ");
            int year = Integer.parseInt(sc.nextLine());

            double revenue = invoiceService.getRevenueByMonth(month, year);

            System.out.println("--------------------------------------");
            System.out.println("Doanh thu tháng " + month + "/" + year + ": " + revenue);
            System.out.println("--------------------------------------");

        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập không hợp lệ.");
        }
    }

    // Thống kê doanh thu theo năm
    public void revenueByYear() {
        try {
            System.out.print("Nhập năm: ");
            int year = Integer.parseInt(sc.nextLine());

            double revenue = invoiceService.getRevenueByYear(year);

            System.out.println("--------------------------------------");
            System.out.println("Doanh thu năm " + year + ": " + revenue);
            System.out.println("--------------------------------------");

        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập không hợp lệ.");
        }
    }
}
