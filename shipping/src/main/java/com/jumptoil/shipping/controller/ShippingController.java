package com.jumptoil.shipping.controller;

import org.springframework.web.bind.annotation.*;
import com.jumptoil.shipping.service.ShippingService;
import com.jumptoil.shipping.dto.ShippingRequest;
import com.jumptoil.shipping.dto.ShippingResponse;

@RestController
@RequestMapping("/api/v1/shipping")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    // Get shipping charge from warehouse to customer
    @GetMapping("/charge")
    public ShippingResponse getShippingCharge(@RequestParam Long warehouseId,
                                              @RequestParam Long customerId,
                                               @RequestParam Long productId,
                                              @RequestParam String deliverySpeed) {

        return shippingService.calculateShipping(warehouseId, customerId, productId, deliverySpeed);
    }

    // Calculate full shipping from seller -> nearest warehouse -> customer
    @PostMapping("/charge/calculate")
    public ShippingResponse calculateFull(@RequestBody ShippingRequest request) {

        return shippingService.calculateFullShipping(
                request.getSellerId(),
                request.getCustomerId(),
                request.getProductId(),
                request.getDeliverySpeed());
    }
}