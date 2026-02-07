package com.shop.nearshopmap.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which user placed the order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Total amount of the order
    @Column(nullable = false)
    private double totalAmount;

    // Order status: PLACED, CANCELLED, DELIVERED
    @Column(nullable = false)
    private String status;

    // Order created time
    @Column(nullable = false)
    private LocalDateTime createdAt;

    // ===== Constructors =====
    public Order() {
        this.createdAt = LocalDateTime.now();
        this.status = "PLACED";
    }

    // ===== Getters & Setters =====

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
