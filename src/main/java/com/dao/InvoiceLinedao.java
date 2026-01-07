package com.dao;

import com.entity.InvoiceLine;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class InvoiceLinedao {

    // Save invoice line
    public void save(InvoiceLine line) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(line);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Update invoice line
    public void update(InvoiceLine line) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.update(line);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Get by ID
    public InvoiceLine getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(InvoiceLine.class, id);
        }
    }

    // Get all lines for an invoice
    public List<InvoiceLine> getByInvoice(Long invoiceId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from InvoiceLine l where l.invoice.id=:iid", InvoiceLine.class)
                    .setParameter("iid", invoiceId)
                    .list();
        }
    }

    // Delete line
    public void delete(InvoiceLine line) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.delete(line);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}