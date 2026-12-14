package com.viva.audit;

import com.viva.audit.context.UserContext;
import com.viva.audit.entity.AuditLog;
import com.viva.audit.entity.Product;
import com.viva.audit.service.ProductService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("auditPU");
        EntityManager em = factory.createEntityManager();

        try {
            ProductService service = new ProductService(em);

            UserContext.setCurrentUser("viva_student");
            Product product = service.create("Laptop", 55000.00);
            System.out.println("Created: " + product);

            UserContext.setCurrentUser("faculty_user");
            service.updatePrice(product.getId(), 52500.00);
            service.delete(product.getId());

            System.out.println("\nAUDIT LOG RECORDS");
            for (AuditLog log : service.getAuditLogs()) {
                System.out.println(log);
            }
        } finally {
            UserContext.clear();
            em.close();
            factory.close();
        }
    }
}
