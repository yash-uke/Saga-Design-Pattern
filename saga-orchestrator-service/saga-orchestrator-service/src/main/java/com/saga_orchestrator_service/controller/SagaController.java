package com.saga_orchestrator_service.controller;

import com.saga_orchestrator_service.dto.OrderRequest;
import com.saga_orchestrator_service.service.SagaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/saga")
public class SagaController {

    private final SagaService sagaService;

    public SagaController(SagaService sagaService) {
        this.sagaService = sagaService;
    }

    @PostMapping("/order")
    public String createOrder(
            @RequestBody OrderRequest request) {

        return sagaService.createOrder(request);
    }
}