// package com.jumptoil.shipping.repository;

// public class ProductRepository {
    
// }

package com.jumptoil.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumptoil.shipping.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}