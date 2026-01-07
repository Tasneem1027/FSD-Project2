package com.dao;

import com.entity.Payment;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class Paymentdao {

    // Save payment
    public void save(Payment p) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Update payment
    public void update(Payment p) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.update(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Get payment by ID
    public Payment getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Payment.class, id);
        }
    }

    // Get all payments
    public List<Payment> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Payment", Payment.class).list();
        }
    }

    // Get payments by invoice
    public List<Payment> getByInvoice(Long invoiceId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Payment p where p.invoice.id=:iid", Payment.class)
                    .setParameter("iid", invoiceId)
                    .list();
        }
    }
}