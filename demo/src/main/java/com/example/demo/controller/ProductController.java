package com.example.demo.controller;

import com.example.demo.domain.*;
<<<<<<< HEAD
import com.example.demo.dto.ProductDTO;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import com.example.demo.service.ProductService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
<<<<<<< HEAD
import java.util.stream.Collectors;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
<<<<<<< HEAD
=======
@CrossOrigin(origins = "http://localhost:3000")
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
public class ProductController {
    private final ProductService productService;

    @GetMapping
<<<<<<< HEAD
    public List<ProductDTO> all(){
        return productService.all().stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> byId(@PathVariable Long id){
        return productService.byId(id)
                .map(ProductDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/gender/{gender}")
    public List<ProductDTO> byGender(@PathVariable Gender gender){
        return productService.byGender(gender).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/category/{categoryId}")
    public List<ProductDTO> byCategory(@PathVariable Long categoryId) {
        return productService.byCategory(categoryId).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/search")
    public List<ProductDTO> search(@RequestParam String keyword) {
        return productService.searchByKeyword(keyword).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/featured")
    public List<ProductDTO> getFeatured() {
        return productService.getFeaturedProducts().stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/brand/{brand}")
    public List<ProductDTO> byBrand(@PathVariable String brand) {
        return productService.searchByBrand(brand).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }
=======
    public List<Product> all(){return productService.all();}

    @GetMapping("/{id}")
    public ResponseEntity<Product> byId(@PathVariable Long id){
        return productService.byId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/gender/{gender}")
    public List<Product> byGender(@PathVariable Gender gender){return productService.byGender(gender);}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody CreateProductRequest req){
        Product p = productService.createProduct(req.categoryId, req.name, req.description, req.brand, req.gender);
        return ResponseEntity.ok(p);
    }

<<<<<<< HEAD
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody UpdateProductRequest req){
        Product updated = productService.updateProduct(id, req.name, req.description, req.brand, req.imageUrl, req.isFeatured, req.isActive);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    @PostMapping("/{id}/variants")
    public ResponseEntity<ProductVariant> addVariant(@PathVariable Long id, @RequestBody AddVariantRequest req){
        ProductVariant v = productService.addVariant(id, req.size, req.price, req.stock, req.sku);
        return ResponseEntity.ok(v);
    }

<<<<<<< HEAD
    @PutMapping("/variants/{variantId}")
    public ResponseEntity<ProductVariant> updateVariant(@PathVariable Long variantId, @RequestBody UpdateVariantRequest req){
        ProductVariant v = productService.updateVariant(variantId, req.price, req.stock);
        return ResponseEntity.ok(v);
    }

    @DeleteMapping("/variants/{variantId}")
    public ResponseEntity<Void> deleteVariant(@PathVariable Long variantId){
        productService.deleteVariant(variantId);
        return ResponseEntity.noContent().build();
    }

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    @Data
    public static class CreateProductRequest {
        public Long categoryId;
        public String name;
        public String description;
        public String brand;
        public Gender gender;
    }

    @Data
<<<<<<< HEAD
    public static class UpdateProductRequest {
        public String name;
        public String description;
        public String brand;
        public String imageUrl;
        public Boolean isFeatured;
        public Boolean isActive;
    }

    @Data
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
    public static class AddVariantRequest {
        public BottleSize size;
        public BigDecimal price;
        public Integer stock;
        public String sku;
    }
<<<<<<< HEAD

    @Data
    public static class UpdateVariantRequest {
        public BigDecimal price;
        public Integer stock;
    }
}

=======
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
