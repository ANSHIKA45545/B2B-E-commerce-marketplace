package com.jumptoil.shipping.controller;

import org.springframework.web.bind.annotation.*;
import com.jumptoil.shipping.service.ShippingService;
import com.jumptoil.shipping.model.Warehouse;

@RestController
@RequestMapping("/api/v1/warehouse")
public class WarehouseController {

    private final ShippingService shippingService;

    public WarehouseController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @GetMapping("/nearest")
    public Warehouse getNearestWarehouse(@RequestParam Long sellerId) {
        return shippingService.findNearestWarehouse(sellerId);
    }
}