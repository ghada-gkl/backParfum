package com.example.demo.controller;

import com.example.demo.domain.Wishlist;
import com.example.demo.service.WishlistService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {
    private final WishlistService wishlistService;

    @GetMapping("/{userId}")
    public List<Wishlist> getUserWishlist(@PathVariable Long userId) {
        return wishlistService.getUserWishlist(userId);
    }

    @GetMapping("/{userId}/check/{productId}")
    public ResponseEntity<Map<String, Boolean>> checkWishlist(
            @PathVariable Long userId, 
            @PathVariable Long productId) {
        Boolean isInWishlist = wishlistService.isInWishlist(userId, productId);
        return ResponseEntity.ok(Map.of("inWishlist", isInWishlist));
    }

    @PostMapping
    public ResponseEntity<Wishlist> addToWishlist(@RequestBody WishlistRequest request) {
        Wishlist wishlist = wishlistService.addToWishlist(request.userId, request.productId);
        return ResponseEntity.ok(wishlist);
    }

    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<Void> removeFromWishlist(
            @PathVariable Long userId, 
            @PathVariable Long productId) {
        wishlistService.removeFromWishlist(userId, productId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/toggle")
    public ResponseEntity<Void> toggleWishlist(@RequestBody WishlistRequest request) {
        wishlistService.toggleWishlist(request.userId, request.productId);
        return ResponseEntity.ok().build();
    }

    @Data
    public static class WishlistRequest {
        private Long userId;
        private Long productId;
    }
}
