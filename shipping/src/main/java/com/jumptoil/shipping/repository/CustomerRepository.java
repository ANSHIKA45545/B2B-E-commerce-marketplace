// package com.jumptoil.shipping.repository;

// public class CustomerRepository {
    
// }

package com.jumptoil.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jumptoil.shipping.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}