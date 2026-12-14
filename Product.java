package com.viva.audit.entity;

import com.viva.audit.listener.AuditListener;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "products")
@EntityListeners(AuditListener.class)
public class Product {
    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false)
    private double price;

    protected Product() { }

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', price=" + price + "}";
    }
}
