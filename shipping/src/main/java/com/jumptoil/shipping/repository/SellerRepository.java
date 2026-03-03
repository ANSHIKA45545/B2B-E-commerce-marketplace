// package com.jumptoil.shipping.repository;

// public class SellerRepository {
    
// }

package com.jumptoil.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumptoil.shipping.model.Seller;

public interface SellerRepository extends JpaRepository<Seller, Long> {
}