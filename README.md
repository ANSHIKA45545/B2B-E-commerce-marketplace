# Kirana Store

## Overview
This project is a **B2B E-Commerce Shipping Charge Estimator**.  
It calculates shipping charges for delivering products from sellers to customers via warehouses. The system is designed for Kirana stores in India to order products efficiently.

---

## Features
- **Get Nearest Warehouse**: Finds the nearest warehouse for a seller’s product.
- **Calculate Shipping Charge**: Computes shipping cost from a warehouse to a customer based on distance, product weight, and delivery speed.
- **Full Shipping Calculation**: Combines nearest warehouse selection and shipping charge calculation from seller to customer.
- **Supports Delivery Speeds**:
  - **Standard**: Rs 10 base + calculated shipping cost.
  - **Express**: Rs 10 base + Rs 1.2 per kg extra + calculated shipping cost.
- **Transport Modes** based on distance:
  - Mini Van: 0–100 km → Rs 3/km/kg
  - Truck: 100–500 km → Rs 2/km/kg
  - Aeroplane: 500+ km → Rs 1/km/kg
- Exception handling for missing sellers, customers, warehouses, and products.

---

## Technologies Used
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **H2 In-Memory Database**
- **RESTful APIs**

---

## Project Structure
```
com.jumptoil.shipping
├── controller # REST controllers for Seller, Warehouse, Shipping
├── service # Business logic for shipping calculations
├── repository # JPA repositories for database operations
├── model # Entities: Seller, Customer, Warehouse, Product
├── dto # Data Transfer Objects: ShippingRequest, ShippingResponse
└── ShippingApplication.java # Spring Boot main class
```

---

---

## API Endpoints

### 1. Get Nearest Warehouse
 - GET /api/v1/warehouse/nearest?sellerId={sellerId}&productId={productId} 

**Response Example:**
```json
{
  "warehouseId": 1,
  "warehouseLocation": { "lat": 12.99999, "long": 37.923273 }
}
```

### 2. Get Shipping Charge
- GET /api/v1/shipping/charge?warehouseId={warehouseId}&customerId={customerId}&productId={productId}&deliverySpeed={standard|express}

**Response Example:**
```json
{
  "warehouseId": 1,
  "distance": 1585.97,
  "shippingCost": 803.59
}
```

### 3. Calculate Full Shipping
- POST /api/v1/shipping/charge/calculate

```Request Body Example:

{
  "sellerId": 1,
  "customerId": 1,
  "productId": 1,
  "deliverySpeed": "express"
}
```
```Response Example:

{
  "warehouseId": 1,
  "distance": 1585.97,
  "shippingCost": 803.59
}
```

### How to Run

1. Clone the repository.
2. Import into IDE (IntelliJ/Eclipse).
3. Run ShippingApplication.java.
4. Access APIs via Postman or Browser:
  - H2 Console: http://localhost:8080/h2-console
  - API Base URL: http://localhost:8080/api/v1/

### Notes
- The assignment includes exception handling for invalid IDs and missing entities.
- Distances are calculated using Haversine formula.
- Shipping cost is dynamically calculated based on product weight and transport mode.

## Future Improvements
- Add unit tests for all APIs.
- Implement authentication and authorization for sellers and customers.
- Improve shipping cost calculations with real-time traffic or courier APIs.
- Add more transport modes or dynamic pricing based on weight/volume.

 -> Anshika Yadav
