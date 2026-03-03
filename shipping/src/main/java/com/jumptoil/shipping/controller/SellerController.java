package com.jumptoil.shipping.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.jumptoil.shipping.repository.SellerRepository;
import com.jumptoil.shipping.model.Seller;

@RestController
@RequestMapping("/sellers")
public class SellerController {

    private final SellerRepository sellerRepository;

    public SellerController(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @GetMapping
    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }
}