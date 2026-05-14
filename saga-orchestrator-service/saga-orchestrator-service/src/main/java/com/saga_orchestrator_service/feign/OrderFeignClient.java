package com.saga_orchestrator_service.feign;

import com.saga_orchestrator_service.dto.Order;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "saga-order-service",
        url = "http://localhost:8081")
public interface OrderFeignClient {

    @PostMapping("/orders")
    Order createOrder(@RequestBody Order order);

    @PutMapping("/orders/{id}/status")
    Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status);
}