package com.viva.audit.service;

import com.viva.audit.context.AuditEvent;
import com.viva.audit.context.AuditEventQueue;
import com.viva.audit.entity.AuditLog;
import com.viva.audit.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class ProductService {
    private final EntityManager entityManager;

    public ProductService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Product create(String name, double price) {
        return inTransaction(() -> {
            Product product = new Product(name, price);
            entityManager.persist(product);
            entityManager.flush();
            saveQueuedAuditLogs();
            return product;
        });
    }

    public void updatePrice(String id, double newPrice) {
        inTransaction(() -> {
            Product product = entityManager.find(Product.class, id);
            if (product == null) throw new IllegalArgumentException("Product not found: " + id);
            product.setPrice(newPrice);
            entityManager.flush();
            saveQueuedAuditLogs();
            return null;
        });
    }

    public void delete(String id) {
        inTransaction(() -> {
            Product product = entityManager.find(Product.class, id);
            if (product == null) throw new IllegalArgumentException("Product not found: " + id);
            entityManager.remove(product);
            entityManager.flush();
            saveQueuedAuditLogs();
            return null;
        });
    }

    public List<AuditLog> getAuditLogs() {
        return entityManager.createQuery(
                "select a from AuditLog a order by a.timestamp", AuditLog.class).getResultList();
    }

    private void saveQueuedAuditLogs() {
        for (AuditEvent event : AuditEventQueue.drain()) {
            entityManager.persist(new AuditLog(event.entityName(), event.entityId(),
                    event.action(), event.timestamp(), event.username()));
        }
    }

    private <T> T inTransaction(java.util.concurrent.Callable<T> work) {
        EntityTransaction tx = entityManager.getTransaction();
        try {
            tx.begin();
            T result = work.call();
            tx.commit();
            return result;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            AuditEventQueue.clear();
            throw new RuntimeException("Database operation failed", ex);
        }
    }
}
