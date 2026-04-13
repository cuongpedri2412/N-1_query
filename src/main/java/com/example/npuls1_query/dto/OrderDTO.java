package com.example.npuls1_query.dto;

public class OrderDTO {

    private Long orderId;
    private String customerName;
    private int amount;

    public OrderDTO(Long orderId, String customerName, int amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public Long getOrderId() {
        return orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public int getAmount() {
        return amount;
    }
}
