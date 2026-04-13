package com.example.npuls1_query.service;

import com.example.npuls1_query.dto.OrderDTO;
import com.example.npuls1_query.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public List<OrderDTO> getDTO() {
        return repo.getAllOrderDTO();
    }

    public List<OrderDTO> getNative() {
        return repo.getAllOrderNative()
                .stream()
                .map(o -> new OrderDTO(
                        ((Number)o[0]).longValue(),
                        (String)o[1],
                        ((Number)o[2]).intValue()
                ))
                .toList();
    }
}
