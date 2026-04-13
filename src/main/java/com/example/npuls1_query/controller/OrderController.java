package com.example.npuls1_query.controller;


import com.example.npuls1_query.dto.OrderDTO;
import com.example.npuls1_query.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }
    @GetMapping("/n1")
    public List<OrderDTO> n1() {
        return service.getN1();
    }

    @GetMapping("/dto")
    public List<OrderDTO> dto() {
        return service.getDTO();
    }

    @GetMapping("/native")
    public List<OrderDTO> nativeQuery() {
        return service.getNative();
    }
}
