package com.example.npuls1_query.repository;

import com.example.npuls1_query.dto.OrderDTO;
import com.example.npuls1_query.entity.Order;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
//Cach 1: JPQL + DTO
    @Query("SELECT new com.example.npuls1_query.dto.OrderDTO(o.id, c.name, o.amount) " +
            "FROM Order o JOIN Customer c ON o.customerId = c.id")
    List<OrderDTO> getAllOrderDTO();
//Cach 2: Query native
    @Query(value = "SELECT o.id, c.name, o.amount " +
            "FROM orders o JOIN customer c ON o.customer_id = c.id",
            nativeQuery = true)
    List<Object[]> getAllOrderNative();
}
