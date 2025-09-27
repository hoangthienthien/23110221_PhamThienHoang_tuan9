package com.example.demo.graph.resolver;

import graphql.kickstart.tools.GraphQLResolver;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class ProductResolver implements GraphQLResolver<Product> {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ProductResolver(UserRepository userRepository,
                           CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // Lấy User cho Product
    public User user(Product product) {
        if (product.getUser() == null) return null;
        return userRepository.findById(product.getUser().getId()).orElse(null);
    }

    // Lấy Category cho Product
    public Category category(Product product) {
        if (product.getCategory() == null) return null;
        return categoryRepository.findById(product.getCategory().getId()).orElse(null);
    }
}
