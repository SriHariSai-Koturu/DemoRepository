package com.fresco.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fresco.ecommerce.models.Cart;
import com.fresco.ecommerce.models.UserInfo;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer> {
    Optional<Cart> findByUserUsername(UserInfo userInfo);

	Optional<Cart> findByUserUsername(String username);
}