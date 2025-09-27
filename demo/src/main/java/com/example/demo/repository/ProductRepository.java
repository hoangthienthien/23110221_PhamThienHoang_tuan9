package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Lấy tất cả product theo price ASC
    List<Product> findAllByOrderByPriceAsc();

    // Lấy tất cả product theo categoryId
    List<Product> findByCategoryId(Long categoryId);
}
