package com.saga_order_service.controller;

import com.saga_order_service.contants.OrderStatus;
import com.saga_order_service.entity.Order;
import com.saga_order_service.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setStatus(OrderStatus.CREATED);
        return repository.save(order);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status){

        Order order = repository.findById(id).orElseThrow();
        order.setStatus(status);
        return repository.save(order);
    }

}
