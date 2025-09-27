package com.example.demo.graph.mutation;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.stereotype.Component;

@Component
public class CategoryMutation {

    private final CategoryRepository categoryRepository;

    public CategoryMutation(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name, String images) {
        Category category = Category.builder()
                .name(name)
                .images(images)
                .build();
        return categoryRepository.save(category);
    }

    public Category updateCategory(Long id, String name, String images) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));

        if (name != null) category.setName(name);
        if (images != null) category.setImages(images);
        return categoryRepository.save(category);
    }

    public boolean deleteCategory(Long id) {
        categoryRepository.deleteById(id);
        return true;
    }
}
