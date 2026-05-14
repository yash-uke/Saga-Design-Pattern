package com.saga_inventory_service.controller;

import com.saga_inventory_service.dto.InventoryRequest;
import com.saga_inventory_service.entity.Inventory;
import com.saga_inventory_service.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(InventoryRepository repository){
        this.repository = repository;
    }

    @PostMapping("/reserve")
    @Transactional
    public String reserveInventory(
            @RequestBody InventoryRequest request) {

        Inventory inventory =
                repository.findByProductCode(request.getProductCode());

        if(inventory.getAvailanleQuantity()
            < request.getQuantity()){

            throw new RuntimeException("Insufficient inventory");
        }

        inventory.setAvailanleQuantity(inventory.getAvailanleQuantity() - request.getQuantity());
        repository.save(inventory);

        return "INVENTORY RESERVED";
    }
    @PostMapping("/release")
    @Transactional
    public String releaseInventory(
            @RequestBody InventoryRequest request){

        Inventory inventory =
                repository.findByProductCode(
                        request.getProductCode());

        inventory.setAvailanleQuantity(
                inventory.getAvailanleQuantity()
                        + request.getQuantity());

        repository.save(inventory);

        return "INVENTORY RELEASED";
    }
}

// INSERT INTO inventory(product_code, available_quantity) VALUES ('IPHONE', 10);