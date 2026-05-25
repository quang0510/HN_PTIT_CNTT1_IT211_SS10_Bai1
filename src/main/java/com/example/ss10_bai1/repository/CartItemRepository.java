package com.example.ss10_bai1.repository;

import com.example.ss10_bai1.model.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    @Query(" from CartItem ct where ct.userId = :userId and ct.productId = :productId")
    Optional<CartItem> findByUserIdAndProductId(@Param("userId") String userId, @Param("productId") String productId );

    @Query("from CartItem where userId = :userId")
    List<CartItem> findAllByUserId(@Param("userId") String userId);
}