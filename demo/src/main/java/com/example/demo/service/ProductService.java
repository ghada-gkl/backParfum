package com.example.demo.service;

import com.example.demo.domain.*;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductVariantRepository variantRepository;

    public Product createProduct(Long categoryId, String name, String description, String brand, Gender gender){
        Category cat = categoryRepository.findById(categoryId).orElseThrow();
        Product p = Product.builder()
                .category(cat)
                .name(name)
                .description(description)
                .brand(brand)
                .gender(gender)
                .build();
        return productRepository.save(p);
    }

    public ProductVariant addVariant(Long productId, BottleSize size, BigDecimal price, Integer stock, String sku){
        Product product = productRepository.findById(productId).orElseThrow();
        ProductVariant variant = ProductVariant.builder()
                .product(product)
                .size(size)
                .price(price)
                .stock(stock)
                .sku(sku)
                .build();
        return variantRepository.save(variant);
    }

<<<<<<< HEAD
    public List<Product> all(){return productRepository.findAllWithVariantsAndCategory();}
    public Optional<Product> byId(Long id){return productRepository.findByIdWithVariantsAndCategory(id);}
    public List<Product> byGender(Gender g){return productRepository.findByGenderWithVariantsAndCategory(g);}
    
    public List<Product> byCategory(Long categoryId) {
        return productRepository.findByCategoryIdWithVariantsAndCategory(categoryId);
    }
    
    public List<Product> searchByKeyword(String keyword) {
        return productRepository.searchProductsWithVariantsAndCategory(keyword);
    }
    
    public List<Product> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrueWithVariantsAndCategory();
    }
    
    public List<Product> getActiveProducts() {
        return productRepository.findByIsActiveTrue();
    }
    
    public List<Product> searchByBrand(String brand) {
        return productRepository.findByBrandWithVariantsAndCategory(brand);
    }

    public Product updateProduct(Long id, String name, String description, String brand, String imageUrl, Boolean isFeatured, Boolean isActive) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        if (name != null) product.setName(name);
        if (description != null) product.setDescription(description);
        if (brand != null) product.setBrand(brand);
        if (imageUrl != null) product.setImageUrl(imageUrl);
        if (isFeatured != null) product.setIsFeatured(isFeatured);
        if (isActive != null) product.setIsActive(isActive);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public ProductVariant updateVariant(Long variantId, BigDecimal price, Integer stock) {
        ProductVariant variant = variantRepository.findById(variantId).orElseThrow(() -> new RuntimeException("Variant not found"));
        if (price != null) variant.setPrice(price);
        if (stock != null) variant.setStock(stock);
        return variantRepository.save(variant);
    }

    public void deleteVariant(Long variantId) {
        variantRepository.deleteById(variantId);
    }
}

=======
    public List<Product> all(){return productRepository.findAll();}
    public Optional<Product> byId(Long id){return productRepository.findById(id);}
    public List<Product> byGender(Gender g){return productRepository.findByGender(g);}
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
