package com.fresco.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.repository.ProductRepo;
import com.fresco.ecommerce.repository.UserInfoRepository;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserInfoRepository userRepo;

    @GetMapping("/product/search")
    public List<Product> getProducts(@RequestParam String keyword) {
        return productRepo.findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(keyword, keyword);
    }
}