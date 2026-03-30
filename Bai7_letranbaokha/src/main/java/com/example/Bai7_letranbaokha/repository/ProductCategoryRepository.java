package com.example.Bai7_letranbaokha.repository;

import com.example.Bai7_letranbaokha.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
    // Bạn có thể thêm các hàm tìm kiếm nhanh nếu cần
    // Ví dụ: Tìm danh mục theo tên
    ProductCategory findByName(String name);
}