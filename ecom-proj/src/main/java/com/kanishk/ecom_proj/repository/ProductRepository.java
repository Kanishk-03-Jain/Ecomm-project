package com.kanishk.ecom_proj.repository;

import com.kanishk.ecom_proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query("SELECT p from Product p WHERE " +
            "lower(p.name) LIKE lower(concat( '%', :keyword, '%')) OR " +
            "lower(p.description) LIKE lower(concat( '%', :keyword, '%')) OR " +
            "lower(p.brand) LIKE lower(concat( '%', :keyword, '%')) OR " +
            "lower(p.category) LIKE lower(concat( '%', :keyword, '%'))")
    public List<Product> searchProducts(String keyword);
}
