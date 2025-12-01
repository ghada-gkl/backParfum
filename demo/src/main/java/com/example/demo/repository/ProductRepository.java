package com.example.demo.repository;

import com.example.demo.domain.Product;
import com.example.demo.domain.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
<<<<<<< HEAD
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category")
    List<Product> findAllWithVariantsAndCategory();
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.id = :id")
    Optional<Product> findByIdWithVariantsAndCategory(@Param("id") Long id);
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.gender = :gender")
    List<Product> findByGenderWithVariantsAndCategory(@Param("gender") Gender gender);
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.category.id = :categoryId")
    List<Product> findByCategoryIdWithVariantsAndCategory(@Param("categoryId") Long categoryId);
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.isFeatured = true")
    List<Product> findByIsFeaturedTrueWithVariantsAndCategory();
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.brand LIKE %:brand%")
    List<Product> findByBrandWithVariantsAndCategory(@Param("brand") String brand);
    
    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.variants LEFT JOIN FETCH p.category WHERE p.isActive = true AND (p.name LIKE %:keyword% OR p.brand LIKE %:keyword% OR p.description LIKE %:keyword%)")
    List<Product> searchProductsWithVariantsAndCategory(@Param("keyword") String keyword);
    
    List<Product> findByGender(Gender gender);
    
    List<Product> findByCategoryId(Long categoryId);
    
    List<Product> findByBrandContainingIgnoreCase(String brand);
    
    List<Product> findByNameContainingIgnoreCase(String name);
    
    List<Product> findByIsFeaturedTrue();
    
    List<Product> findByIsActiveTrue();
    
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND (p.name LIKE %:keyword% OR p.brand LIKE %:keyword% OR p.description LIKE %:keyword%)")
    List<Product> searchProducts(String keyword);
}

=======

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByGender(Gender gender);
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
