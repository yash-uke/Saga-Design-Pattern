package com.saga_orchestrator_service.feign;

import com.saga_orchestrator_service.dto.Order;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "saga-payment-service",
        url = "http://localhost:8083")
public interface PaymentFeignClient {

    @PostMapping("/payments")
    String makePayment(@RequestBody Order order);
}