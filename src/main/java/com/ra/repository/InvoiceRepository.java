package com.ra.repository;

import com.ra.model.entity.Invoice;
import com.ra.model.entity.InvoiceDetail;

import java.util.List;

public interface InvoiceRepository {
    List<Invoice> findAll();

    Invoice findById(int id);

    boolean save(Invoice invoice, List<InvoiceDetail> invoiceDetails);
}
