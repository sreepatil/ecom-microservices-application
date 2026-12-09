package com.ecom.ecom_application.controller;

import com.ecom.ecom_application.dto.request.CartItemRequest;
import com.ecom.ecom_application.model.CartItem;
import com.ecom.ecom_application.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId,
                                          @RequestBody CartItemRequest request){
        if (!cartService.addToCart(userId, request)){
            return ResponseEntity.status(400).body("Product Out of Stock or User not found or Product not found");
        }
        return ResponseEntity.status(201).build();
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> deleteCart(@RequestHeader("X-User-ID") String userId,
                                           @PathVariable Long productId){

        boolean result = cartService.deleteItemFromCart(userId, productId);

        return result ? ResponseEntity.status(204).build()
                : ResponseEntity.status(400).build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(@RequestHeader("X-User-Id") String userId){

        List<CartItem> response = cartService.getCart(userId);

        return ResponseEntity.status(200).body(response);
    }
}
