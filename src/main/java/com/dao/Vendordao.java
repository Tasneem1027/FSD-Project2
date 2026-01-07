package com.dao;

import com.entity.Vendor;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class Vendordao {

    // Save Vendor
    public void save(Vendor v) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(v);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
    

    // Update Vendor
    public void update(Vendor v) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.update(v);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Get by ID
    public Vendor getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Vendor.class, id);
        }
    }

    // Get All
    public List<Vendor> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Vendor", Vendor.class).list();
        }
    }

    // Get Active Vendors
    public List<Vendor> getActiveVendors() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Vendor v where v.status='ACTIVE' order by v.name", Vendor.class)
                    .list();
        }
    }

    // Search by keyword
    public List<Vendor> searchByKeyword(String keyword) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Vendor v where lower(v.name) like :kw or lower(v.vendorCode) like :kw order by v.name",
                            Vendor.class)
                    .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                    .list();
        }
    }
}