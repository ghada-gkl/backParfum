package com.example.demo.dto;

import com.example.demo.domain.Gender;
import com.example.demo.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.Hibernate;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private String brand;
    private Gender gender;
    private CategoryDTO category;
    private List<ProductVariantDTO> variants;
    private String imageUrl;
    private Boolean isFeatured;
    private Boolean isActive;
    private Instant createdAt;
    private Instant updatedAt;

    public static ProductDTO fromEntity(Product product) {
        List<ProductVariantDTO> variantDTOs = new ArrayList<>();
        
        // Check if variants are initialized before accessing them
        if (Hibernate.isInitialized(product.getVariants()) && product.getVariants() != null) {
            variantDTOs = product.getVariants().stream()
                    .map(ProductVariantDTO::fromEntity)
                    .collect(Collectors.toList());
        }
        
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .brand(product.getBrand())
                .gender(product.getGender())
                .category(product.getCategory() != null && Hibernate.isInitialized(product.getCategory()) 
                    ? CategoryDTO.fromEntity(product.getCategory()) 
                    : null)
                .variants(variantDTOs)
                .imageUrl(product.getImageUrl())
                .isFeatured(product.getIsFeatured())
                .isActive(product.getIsActive())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
