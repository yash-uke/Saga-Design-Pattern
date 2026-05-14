package com.saga_orchestrator_service.service;

import com.saga_orchestrator_service.dto.Order;
import com.saga_orchestrator_service.dto.OrderRequest;
import com.saga_orchestrator_service.feign.InventoryFeignClient;
import com.saga_orchestrator_service.feign.OrderFeignClient;
import com.saga_orchestrator_service.feign.PaymentFeignClient;
import org.springframework.stereotype.Service;

@Service
public class SagaService {

    private final OrderFeignClient orderFeignClient;
    private final InventoryFeignClient inventoryFeignClient;
    private final PaymentFeignClient paymentFeignClient;

    public SagaService(
            OrderFeignClient orderFeignClient,
            InventoryFeignClient inventoryFeignClient,
            PaymentFeignClient paymentFeignClient) {

        this.orderFeignClient = orderFeignClient;
        this.inventoryFeignClient = inventoryFeignClient;
        this.paymentFeignClient = paymentFeignClient;
    }

    public String createOrder(OrderRequest request) {

        // STEP 1 CREATE ORDER

        Order order = new Order();

        order.setProductCode(request.getProductCode());
        order.setQuantity(request.getQuantity());
        order.setAmount(request.getAmount());

        Order savedOrder =
                orderFeignClient.createOrder(order);

        try {

            // STEP 2 RESERVE INVENTORY

            inventoryFeignClient.reserveInventory(request);

            orderFeignClient.updateStatus(
                    savedOrder.getId(),
                    "INVENTORY_RESERVED");

            // STEP 3 PAYMENT

            paymentFeignClient.makePayment(savedOrder);

            orderFeignClient.updateStatus(
                    savedOrder.getId(),
                    "CONFIRMED");

            return "ORDER SUCCESS";

        } catch (Exception e) {

            // COMPENSATION

            inventoryFeignClient.reserveInventory(request);

            orderFeignClient.updateStatus(
                    savedOrder.getId(),
                    "CANCELLED");

            return "ORDER FAILED";
        }
    }
}