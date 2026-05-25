package com.example.ss10_bai1.service;


import com.example.ss10_bai1.model.dto.CartItemCreateDTO;
import com.example.ss10_bai1.model.entity.CartItem;
import com.example.ss10_bai1.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Service
@Slf4j
public class CartItemService {
    @Autowired
    private CartItemRepository cartItemRepository;

    public ResponseEntity<?> addCartItem(CartItemCreateDTO cartItemCreateDTO) {
        log.info("Yêu cầu thêm mới sản phẩm vào giỏ hàng của người dùng {} và product {} với số lượng {}"
                ,cartItemCreateDTO.getUserId(),cartItemCreateDTO.getProductId(),cartItemCreateDTO.getQuantity());
        try {
            CartItem cartItem = cartItemRepository
                    .findByUserIdAndProductId(cartItemCreateDTO.getUserId(),cartItemCreateDTO.getProductId()).orElse(null);
            if(cartItem == null){
                cartItem = new CartItem();
                cartItem.setUserId(cartItemCreateDTO.getUserId());
                cartItem.setProductId(cartItemCreateDTO.getProductId());
                cartItem.setQuantity(cartItemCreateDTO.getQuantity());
                cartItemRepository.save(cartItem);
                log.info("Kết quả  : Thêm mới sản phẩm vào giỏ hàng của người dùng {}",cartItemCreateDTO.getUserId());
                return new ResponseEntity<>(cartItem,HttpStatus.CREATED);
            }else {
                log.info("Kết quả : Cập nhật số lượng sản phẩm {} từ {} -> {}",
                        cartItemCreateDTO.getProductId(),cartItem.getQuantity(),cartItem.getQuantity() + cartItemCreateDTO.getQuantity());
                cartItem.setQuantity(cartItem.getQuantity() + cartItemCreateDTO.getQuantity());
                cartItemRepository.save(cartItem);

                return new ResponseEntity<>(cartItem,HttpStatus.OK);
            }
        }catch (Exception ex){
            return new ResponseEntity<>(ex.getMessage(),HttpStatus.SERVICE_UNAVAILABLE);
        }

    }

    public ResponseEntity<List<CartItem>> findAllByUserId(String userId) {
        return new ResponseEntity<>(cartItemRepository.findAllByUserId(userId),HttpStatus.OK);
    }
}