package com.example.demo.dto;

import com.example.demo.domain.BottleSize;
import com.example.demo.domain.ProductVariant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariantDTO {
    private Long id;
    private BottleSize size;
    private BigDecimal price;
    private Integer stock;
    private String sku;
    private SimpleProductDTO product;

    public static ProductVariantDTO fromEntity(ProductVariant variant) {
        return ProductVariantDTO.builder()
                .id(variant.getId())
                .size(variant.getSize())
                .price(variant.getPrice())
                .stock(variant.getStock())
                .sku(variant.getSku())
                .product(variant.getProduct() != null ? SimpleProductDTO.fromEntity(variant.getProduct()) : null)
                .build();
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SimpleProductDTO {
        private Long id;
        private String name;
        private String brand;
        private String imageUrl;
        
        public static SimpleProductDTO fromEntity(com.example.demo.domain.Product product) {
            return SimpleProductDTO.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .brand(product.getBrand())
                    .imageUrl(product.getImageUrl())
                    .build();
        }
    }
}
