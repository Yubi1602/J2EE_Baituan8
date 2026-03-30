package com.example.Bai7_letranbaokha.service;

import com.example.Bai7_letranbaokha.model.ProductCategory;
import com.example.Bai7_letranbaokha.repository.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;

    // Lấy tất cả danh mục sản phẩm
    public List<ProductCategory> getAll() {
        return productCategoryRepository.findAll();
    }

    // Tìm theo ID
    public ProductCategory getById(Long id) {
        return productCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục sản phẩm"));
    }

    // Lưu hoặc cập nhật
    public void save(ProductCategory category) {
        productCategoryRepository.save(category);
    }

    // Xóa danh mục
    public void delete(Long id) {
        productCategoryRepository.deleteById(id);
    }
}