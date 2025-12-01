package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductVariantRepository variantRepository;
    private final UserService userService;

    private AppUser currentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
<<<<<<< HEAD
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) {
            throw new IllegalStateException("User must be authenticated to access cart");
        }
        return userService.findByUsername(auth.getName())
                .orElseThrow(() -> new IllegalStateException("User not found"));
=======
        return userService.findByUsername(auth.getName()).orElseThrow();
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    }

    public Cart getOrCreateOpenCart(){
        AppUser user = currentUser();
        return cartRepository.findFirstByUserAndStatusOrderByIdDesc(user, CartStatus.OPEN)
                .orElseGet(() -> cartRepository.save(Cart.builder()
                        .user(user)
                        .status(CartStatus.OPEN)
                        .total(BigDecimal.ZERO)
                        .build()));
    }

    public Cart addItem(Long variantId, int quantity){
        Cart cart = getOrCreateOpenCart();
        ProductVariant variant = variantRepository.findById(variantId).orElseThrow();
        if (variant.getStock() < quantity) throw new IllegalStateException("Stock insuffisant");
        // Cherche si déjà présent
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getVariant().getId().equals(variantId))
                .findFirst();
        if(existing.isPresent()){
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + quantity);
            item.setLineTotal(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            cartItemRepository.save(item);
        } else {
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .variant(variant)
                    .quantity(quantity)
                    .unitPrice(variant.getPrice())
                    .lineTotal(variant.getPrice().multiply(BigDecimal.valueOf(quantity)))
                    .build();
            cart.getItems().add(item);
            cartItemRepository.save(item);
        }
        recalcTotal(cart);
        return cartRepository.save(cart);
    }

    public Cart updateQuantity(Long itemId, int quantity){
        CartItem item = cartItemRepository.findById(itemId).orElseThrow();
        if(quantity <= 0){
            removeItem(itemId);
            return getOrCreateOpenCart();
        }
        if(item.getVariant().getStock() < quantity) throw new IllegalStateException("Stock insuffisant");
        item.setQuantity(quantity);
        item.setLineTotal(item.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
        cartItemRepository.save(item);
        Cart cart = item.getCart();
        recalcTotal(cart);
        return cartRepository.save(cart);
    }

    public void removeItem(Long itemId){
        CartItem item = cartItemRepository.findById(itemId).orElseThrow();
        Cart cart = item.getCart();
        cart.getItems().remove(item);
        cartItemRepository.delete(item);
        recalcTotal(cart);
        cartRepository.save(cart);
    }

    private void recalcTotal(Cart cart){
        BigDecimal total = cart.getItems().stream()
                .map(CartItem::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotal(total);
    }
}
<<<<<<< HEAD

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
