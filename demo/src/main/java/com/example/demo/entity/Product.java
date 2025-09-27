package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private int quantity;

    @Column(length = 1000)
    private String desc;

    private double price;

    // Mỗi Product thuộc về 1 User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Mỗi Product thuộc về 1 Category
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}