package com.example.npuls1_query.service;

import com.example.npuls1_query.dto.OrderDTO;
import com.example.npuls1_query.entity.Customer;
import com.example.npuls1_query.entity.Order;
import com.example.npuls1_query.repository.CustomerRepository;
import com.example.npuls1_query.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final CustomerRepository customerRepo;

    public OrderService(OrderRepository repo, CustomerRepository customerRepo) {
        this.repo = repo;
        this.customerRepo = customerRepo;
    }
    public List<OrderDTO> getN1() {

        List<Order> orders = repo.findAll(); // 1 query

        List<OrderDTO> result = new ArrayList<>();

        for (Order o : orders) {
            // mỗi vòng lặp gọi DB 1 lần
            Customer c = customerRepo.findById(o.getCustomerId()).orElse(null);

            result.add(new OrderDTO(
                    o.getId(),
                    c != null ? c.getName() : "Unknown",
                    o.getAmount()
            ));
        }

        return result;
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
