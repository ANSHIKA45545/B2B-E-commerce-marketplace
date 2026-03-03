package com.jumptoil.shipping.dto;

public class ShippingResponse {

    private Long warehouseId;
    private double distance;
    private double shippingCost;

    public ShippingResponse(Long warehouseId, double distance, double shippingCost) {
        this.warehouseId = warehouseId;
        this.distance = Math.round(distance * 100.0) / 100.0;
        this.shippingCost = Math.round(shippingCost * 100.0) / 100.0;
    }

    public Long getWarehouseId() { return warehouseId; }
    public void setWarehouseId(Long warehouseId) { this.warehouseId = warehouseId; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public double getShippingCost() { return shippingCost; }
    public void setShippingCost(double shippingCost) { this.shippingCost = shippingCost; }
}