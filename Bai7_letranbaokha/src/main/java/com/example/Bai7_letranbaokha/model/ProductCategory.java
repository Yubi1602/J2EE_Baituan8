package com.example.Bai7_letranbaokha.model;

import jakarta.persistence.*; // Đảm bảo dùng jakarta
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategory {

    @Id // QUAN TRỌNG: Phải có dòng này
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

    // Constructor 2 tham số để dùng trong DataInitializer
    public ProductCategory(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}