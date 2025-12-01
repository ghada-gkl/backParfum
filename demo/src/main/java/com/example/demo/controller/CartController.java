package com.example.demo.controller;

import com.example.demo.domain.Cart;
import com.example.demo.service.CartService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
<<<<<<< HEAD
import org.springframework.http.HttpStatus;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
<<<<<<< HEAD
=======
@CrossOrigin(origins = "http://localhost:3000")
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
public class CartController {
    private final CartService cartService;

    @GetMapping
<<<<<<< HEAD
    public ResponseEntity<?> get(){
        try {
            return ResponseEntity.ok(cartService.getOrCreateOpenCart());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping("/items")
    public ResponseEntity<?> add(@RequestBody AddItemRequest req){
        try {
            return ResponseEntity.ok(cartService.addItem(req.variantId, req.quantity));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<?> update(@PathVariable Long itemId, @RequestBody UpdateQuantityRequest req){
        try {
            return ResponseEntity.ok(cartService.updateQuantity(itemId, req.quantity));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<?> remove(@PathVariable Long itemId){
        try {
            cartService.removeItem(itemId);
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/clear")
    public ResponseEntity<?> clear(){
        try {
            Cart cart = cartService.getOrCreateOpenCart();
            cart.getItems().forEach(item -> cartService.removeItem(item.getId()));
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage()));
        }
=======
    public Cart get(){return cartService.getOrCreateOpenCart();}

    @PostMapping("/items")
    public Cart add(@RequestBody AddItemRequest req){
        return cartService.addItem(req.variantId, req.quantity);
    }

    @PutMapping("/items/{itemId}")
    public Cart update(@PathVariable Long itemId, @RequestBody UpdateQuantityRequest req){
        return cartService.updateQuantity(itemId, req.quantity);
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> remove(@PathVariable Long itemId){
        cartService.removeItem(itemId);
        return ResponseEntity.noContent().build();
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    }

    @Data
    public static class AddItemRequest {public Long variantId; public int quantity;}
    @Data
    public static class UpdateQuantityRequest {public int quantity;}
<<<<<<< HEAD
    @Data
    public static class ErrorResponse {
        private final String message;
        public ErrorResponse(String message) {
            this.message = message;
        }
    }
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
}
