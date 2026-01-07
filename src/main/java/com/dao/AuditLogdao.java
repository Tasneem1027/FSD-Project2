package com.dao;

import com.entity.AuditLog;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDateTime;
import java.util.List;

public class AuditLogdao {

    // Save audit log
    public void save(AuditLog log) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(log);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Get by ID
    public AuditLog getById(Long id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(AuditLog.class, id);
        }
    }

    // Get all audit logs
    public List<AuditLog> getAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from AuditLog a order by a.atTime desc", AuditLog.class)
                    .list();
        }
    }

    // Delete old logs before cutoff
    public void deleteBefore(LocalDateTime cutoff) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.createQuery("delete from AuditLog a where a.atTime < :cut")
                    .setParameter("cut", cutoff)
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}