package com.dao;

import com.entity.Invoice;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Invoicedao {

    // Save Invoice (Draft / New)
    public void save(Invoice i) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(i);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Update Invoice
    public void update(Invoice i) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.update(i);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Get Invoice by ID
    public Invoice getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Invoice.class, id);
        }
    }

    // Get Invoice by InvoiceNo
    public Invoice getByInvoiceNo(String invoiceNo) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice i where i.invoiceNo=:invNo", Invoice.class)
                    .setParameter("invNo", invoiceNo)
                    .uniqueResult();
        }
    }

    // Get all invoices
    public List<Invoice> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice", Invoice.class).list();
        }
    }

    // Get invoices by status
    public List<Invoice> getByStatus(String status) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice i where i.status=:st", Invoice.class)
                    .setParameter("st", status)
                    .list();
        }
    }

    // Get invoices by Vendor ID
    public List<Invoice> getByVendor(Long vendorId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice i where i.vendor.id=:vid", Invoice.class)
                    .setParameter("vid", vendorId)
                    .list();
        }
    }

    // Get invoices by Department ID
    public List<Invoice> getByDepartment(Long deptId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice i where i.department.id=:did", Invoice.class)
                    .setParameter("did", deptId)
                    .list();
        }
    }

    // Get Overdue Invoices
    public List<Invoice> getOverdueInvoices() {
        LocalDate today = LocalDate.now();
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Invoice i where i.dueDate < :t and i.status not in ('PAID','CANCELLED')",
                            Invoice.class)
                    .setParameter("t", today)
                    .list();
        }
    }

    // Get Paid Invoices
    public List<Invoice> getPaidInvoices() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice i where i.status='PAID'", Invoice.class)
                    .list();
        }
    }

    // Get Total Invoice Amount
    public BigDecimal getTotalInvoiceAmount() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("select coalesce(sum(i.amount),0) from Invoice i", BigDecimal.class)
                    .uniqueResult();
        }
    }

    // HQL Reports examples for dashboard analytics (simplified for 22 reports)
    // You can add more as per your HQL plan (top vendors, monthly spend etc.)
    public BigDecimal totalSpendForYear(int year) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "select coalesce(sum(i.amount),0) from Invoice i where year(i.invoiceDate)=:y and i.status in ('APPROVED','PAID','PARTIALLY_PAID')",
                            BigDecimal.class)
                    .setParameter("y", year)
                    .uniqueResult();
        }
    }

    public List<Object[]> countByStatus() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "select i.status, count(i) from Invoice i group by i.status",
                            Object[].class)
                    .list();
        }
    }

}