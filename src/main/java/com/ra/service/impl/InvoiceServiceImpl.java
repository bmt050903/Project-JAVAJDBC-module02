package com.ra.service.impl;

import com.ra.model.entity.Customer;
import com.ra.model.entity.Invoice;
import com.ra.model.entity.InvoiceDetail;
import com.ra.model.entity.Product;
import com.ra.repository.CustomerRepository;
import com.ra.repository.InvoiceRepository;
import com.ra.repository.ProductRepository;
import com.ra.repository.impl.CustomerRepositoryImpl;
import com.ra.repository.impl.InvoiceRepositoryImpl;
import com.ra.repository.impl.ProductRepositoryImpl;
import com.ra.service.InvoiceService;

import java.time.LocalDate;
import java.util.List;

public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository = new InvoiceRepositoryImpl();
    private final CustomerRepository customerRepository = new CustomerRepositoryImpl();
    private final ProductRepository productRepository = new ProductRepositoryImpl();

    @Override
    public boolean createInvoice(Invoice invoice, List<InvoiceDetail> invoiceDetails) {
        Customer customer = customerRepository.findByid(invoice.getCustomerId());

        if (customer == null) {
            System.out.println("Khách hàng không tồn tại.");
            return false;
        }

        double totalAmount = 0;

        for (InvoiceDetail detail : invoiceDetails) {
            Product product = productRepository.findById(detail.getProductId());

            if (product == null) {
                System.out.println("Sản phẩm không tồn tại.");
                return false;
            }

            if (detail.getQuantity() > product.getStock()) {
                System.out.println("Sản phẩm không đủ số lượng.");
                return false;
            }

            detail.setUnitPrice(product.getPrice());
            totalAmount += product.getPrice() * detail.getQuantity();
        }

        invoice.setTotalAmount(totalAmount);

        return invoiceRepository.save(invoice, invoiceDetails);
    }

    @Override
    public List<Invoice> getInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public Invoice findById(int id) {
        return invoiceRepository.findById(id);
    }

    @Override
    public List<Invoice> searchInvoices(String keyword) {
        return invoiceRepository.findAll()
                .stream()
                .filter(invoice -> {
                    Customer customer = customerRepository.findByid(invoice.getCustomerId());

                    boolean matchCustomerName = customer != null &&
                            customer.getName().toLowerCase().contains(keyword.toLowerCase());

                    boolean matchDate = invoice.getCreatedAt()
                            .toLocalDate()
                            .toString()
                            .contains(keyword);

                    return matchCustomerName || matchDate;
                })
                .toList();
    }

    @Override
    public double getRevenueByDay(LocalDate date) {
        return invoiceRepository.findAll()
                .stream()
                .filter(invoice -> invoice.getCreatedAt().toLocalDate().equals(date))
                .mapToDouble(Invoice::getTotalAmount)
                .sum();
    }

    @Override
    public double getRevenueByMonth(int month, int year) {
        return invoiceRepository.findAll()
                .stream()
                .filter(invoice ->
                        invoice.getCreatedAt().getMonthValue() == month &&
                                invoice.getCreatedAt().getYear() == year)
                .mapToDouble(Invoice::getTotalAmount)
                .sum();
    }

    @Override
    public double getRevenueByYear(int year) {
        return invoiceRepository.findAll()
                .stream()
                .filter(invoice -> invoice.getCreatedAt().getYear() == year)
                .mapToDouble(Invoice::getTotalAmount)
                .sum();
    }
}
