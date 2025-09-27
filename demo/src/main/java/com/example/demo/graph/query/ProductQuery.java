package com.example.demo.graph.query;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductQuery {

    private final ProductRepository productRepository;

    public ProductQuery(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Lấy tất cả product sort theo price ASC
    public List<Product> productsSortedByPriceAsc() {
        return productRepository.findAllByOrderByPriceAsc();
    }

    // Lấy tất cả product theo 1 category
    public List<Product> productsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
