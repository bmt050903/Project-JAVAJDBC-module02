package com.ra.repository.impl;

import com.ra.config.DBConnection;
import com.ra.model.entity.Invoice;
import com.ra.model.entity.InvoiceDetail;
import com.ra.repository.InvoiceRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InvoiceRepositoryImpl implements InvoiceRepository {


    @Override
    public List<Invoice> findAll() {
        List<Invoice> invoices = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM invoice ORDER BY id");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Invoice invoice = new Invoice();

                invoice.setId(rs.getInt("id"));
                invoice.setCustomerId(rs.getInt("customer_id"));
                invoice.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                invoice.setTotalAmount(rs.getDouble("total_amount"));

                invoices.add(invoice);
            }

            DBConnection.closeConnection(conn);
        }catch (Exception e){
            e.printStackTrace();
        }
        return invoices;
    }

    @Override
    public Invoice findById(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM invoice WHERE id = ?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Invoice invoice = new Invoice();

                invoice.setId(rs.getInt("id"));
                invoice.setCustomerId(rs.getInt("customer_id"));
                invoice.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                invoice.setTotalAmount(rs.getDouble("total_amount"));

                return invoice;
            }
            DBConnection.closeConnection(conn);
        }catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean save(Invoice invoice, List<InvoiceDetail> invoiceDetails) {
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            int invoiceId = insertInvoice(conn, invoice);

            if (invoiceId == 0) {
                conn.rollback();
                return false;
            }

            for (InvoiceDetail detail : invoiceDetails) {
                insertInvoiceDetail(conn, invoiceId, detail);
                updateProductStock(conn, detail);
            }

            conn.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        finally {
            DBConnection.closeConnection(conn);
        }
        return false;
    }

    private int insertInvoice(Connection conn, Invoice invoice) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO invoice(customer_id, total_amount) VALUES (?, ?)",
                Statement.RETURN_GENERATED_KEYS
        );

        ps.setInt(1, invoice.getCustomerId());
        ps.setDouble(2, invoice.getTotalAmount());

        int row = ps.executeUpdate();

        if (row == 0) {
            return 0;
        }

        ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            return rs.getInt(1);
        }

        return 0;
    }

    private void insertInvoiceDetail(Connection conn, int invoiceId, InvoiceDetail detail) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO invoice_details(invoice_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?)"
        );

        ps.setInt(1, invoiceId);
        ps.setInt(2, detail.getProductId());
        ps.setInt(3, detail.getQuantity());
        ps.setDouble(4, detail.getUnitPrice());

        ps.executeUpdate();
    }

    private void updateProductStock(Connection conn, InvoiceDetail detail) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
                "UPDATE product SET stock = stock - ? WHERE id = ?"
        );

        ps.setInt(1, detail.getQuantity());
        ps.setInt(2, detail.getProductId());

        ps.executeUpdate();
    }
}
