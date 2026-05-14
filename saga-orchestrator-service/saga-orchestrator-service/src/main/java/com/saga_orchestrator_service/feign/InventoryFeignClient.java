package com.saga_orchestrator_service.feign;

import com.saga_orchestrator_service.dto.OrderRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "saga-inventory-service",
        url = "http://localhost:8082")
public interface InventoryFeignClient {

    @PostMapping("/inventory/reserve")
    String reserveInventory(
            @RequestBody OrderRequest request);
}