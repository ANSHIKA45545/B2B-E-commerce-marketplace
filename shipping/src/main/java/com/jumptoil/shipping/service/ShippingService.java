package com.jumptoil.shipping.service;

import com.jumptoil.shipping.dto.ShippingResponse;
import com.jumptoil.shipping.model.*;
import com.jumptoil.shipping.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShippingService {

    private final SellerRepository sellerRepository;
    private final WarehouseRepository warehouseRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public ShippingService(SellerRepository sellerRepository,
                           WarehouseRepository warehouseRepository,
                           CustomerRepository customerRepository,
                           ProductRepository productRepository) {
        this.sellerRepository = sellerRepository;
        this.warehouseRepository = warehouseRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    // API 1: Find nearest warehouse for a seller
    public Warehouse findNearestWarehouse(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        List<Warehouse> warehouses = warehouseRepository.findAll();
        if (warehouses.isEmpty()) {
            throw new RuntimeException("No warehouses found");
        }

        Warehouse nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Warehouse warehouse : warehouses) {
            double distance = calculateDistance(
                    seller.getLatitude(), seller.getLongitude(),
                    warehouse.getLatitude(), warehouse.getLongitude());

            if (distance < minDistance) {
                minDistance = distance;
                nearest = warehouse;
            }
        }

        return nearest;
    }

    // API 2: Calculate shipping from warehouse -> customer
    public ShippingResponse calculateShipping(Long warehouseId,
                                              Long customerId,
                                              Long productId,
                                              String deliverySpeed) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Calculate distance between warehouse and customer
        double distance = calculateDistance(
                warehouse.getLatitude(), warehouse.getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        // Weight of the product
        double weight = product.getWeight();

        // Determine transport mode rate
        double rate;
        if (distance <= 100) {
            rate = 3; // Mini Van
        } else if (distance <= 500) {
            rate = 2; // Truck
        } else {
            rate = 1; // Aeroplane
        }

        double shippingCost = distance * rate * weight;

        // Add base courier charge
        double baseCharge = 10;
        shippingCost += baseCharge;

        // Add express delivery extra if needed
        if ("express".equalsIgnoreCase(deliverySpeed)) {
            shippingCost += (1.2 * weight);
        }

        return new ShippingResponse(
                warehouse.getId(),
                round(distance),
                round(shippingCost)
        );
    }

    // API 3: Calculate full shipping from seller -> nearest warehouse -> customer
    public ShippingResponse calculateFullShipping(Long sellerId,
                                                  Long customerId,
                                                  Long productId,
                                                  String deliverySpeed) {
        Warehouse nearest = findNearestWarehouse(sellerId);
        return calculateShipping(nearest.getId(), customerId, productId, deliverySpeed);
    }

    // Haversine formula to calculate distance in Km
    private double calculateDistance(double lat1, double lon1,
                                     double lat2, double lon2) {
        final int R = 6371; // Earth's radius in Km

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    // Helper to round numbers to 2 decimal places
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}