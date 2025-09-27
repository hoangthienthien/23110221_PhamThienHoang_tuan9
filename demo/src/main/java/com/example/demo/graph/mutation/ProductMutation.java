package com.example.demo.graph.mutation;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class ProductMutation {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ProductMutation(ProductRepository productRepository,
                           UserRepository userRepository,
                           CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    public Product createProduct(String title, int quantity, String desc, double price,
                                 Long userId, Long categoryId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Category category = categoryRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + userId));


        Product product = Product.builder()
                .title(title)
                .quantity(quantity)
                .desc(desc)
                .price(price)
                .user(user)
                .category(category)
                .build();

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, String title, Integer quantity,
                                 String desc, Double price, Long userId, Long categoryId) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (title != null) product.setTitle(title);
        if (quantity != null) product.setQuantity(quantity);
        if (desc != null) product.setDesc(desc);
        if (price != null) product.setPrice(price);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));


        return productRepository.save(product);
    }

    public boolean deleteProduct(Long id) {
        productRepository.deleteById(id);
        return true;
    }
}
