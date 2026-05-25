package com.example.ss10_bai1.controller;

import com.example.ss10_bai1.model.dto.CartItemCreateDTO;
import com.example.ss10_bai1.service.CartItemService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carts")
public class CartItemController {
    @Autowired
    private CartItemService cartItemService ;

    @PostMapping
    public ResponseEntity<?> addCartItem(@Valid @RequestBody CartItemCreateDTO cartItemCreateDTO) {
        return cartItemService.addCartItem(cartItemCreateDTO);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getCartItemByUserId(@PathVariable String userId) {
        return cartItemService.findAllByUserId(userId);
    }
}