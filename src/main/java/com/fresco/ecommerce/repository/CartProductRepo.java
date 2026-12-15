package com.fresco.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fresco.ecommerce.models.Cart;
import com.fresco.ecommerce.models.CartProduct;
import com.fresco.ecommerce.models.Product;

import jakarta.transaction.Transactional;

@Repository
public interface CartProductRepo extends JpaRepository<CartProduct, Integer> {
    Optional<CartProduct> findByCartUserUserIdAndProductProductId(Integer userId, Integer productId);

    @Transactional
    void deleteByCartUserUserIdAndProductProductId(Integer userId, Integer productId);

    Optional<CartProduct> findByCartAndProduct(Optional<Cart> cart, Product product);
}