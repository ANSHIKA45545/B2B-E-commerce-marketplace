// package com.jumptoil.shipping.repository;

// public class WarehouseRepository {
    
// }

package com.jumptoil.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumptoil.shipping.model.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}