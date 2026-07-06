package com.ra.service;

import com.ra.model.entity.Invoice;
import com.ra.model.entity.InvoiceDetail;

import java.time.LocalDate;
import java.util.List;

public interface InvoiceService {
    //tạo đơn hàng
    boolean createInvoice(Invoice invoice, List<InvoiceDetail> invoiceDetails);
    //Xem danh sách hóa đơn
    List<Invoice> getInvoices();

    //Tìm hóa đơn theo id
    Invoice findById(int id);

    //Tìm kiếm hóa đơn theo tên khách hàng hoặc ngày tạo
    List<Invoice> searchInvoices(String keyword);

    // Thống kê doanh thu theo ngày
    double getRevenueByDay(LocalDate date);

    //Thống kê doanh thu theo tháng
    double getRevenueByMonth(int month, int year);

    // Thống kê doanh thu theo năm
    double getRevenueByYear(int year);
}
