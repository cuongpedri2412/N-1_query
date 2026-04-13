package com.example.npuls1_query.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id")
    private Long customerId;

    private int amount;

    public Long getId() { return id; }
    public Long getCustomerId() { return customerId; }
    public int getAmount() { return amount; }

    public void setId(Long id) { this.id = id; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setAmount(int amount) { this.amount = amount; }
}
