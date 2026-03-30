package com.example.Bai7_letranbaokha.config;


import com.example.Bai7_letranbaokha.model.Category;
import com.example.Bai7_letranbaokha.model.ProductCategory;
import com.example.Bai7_letranbaokha.repository.CategoryRepository;
import com.example.Bai7_letranbaokha.repository.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository courseCatRepo;
    private final ProductCategoryRepository productCatRepo;

    @Override
    public void run(String... args) throws Exception {
        // 1. Khởi tạo danh mục Khóa học
        if (courseCatRepo.count() == 0) {
            courseCatRepo.saveAll(List.of(
                    new Category(null, "Công nghệ thông tin"),
                    new Category(null, "Kinh tế & Tài chính"),
                    new Category(null, "Kỹ năng mềm")
            ));
        }

        // 2. Khởi tạo danh mục Sản phẩm thời trang
        if (productCatRepo.count() == 0) {
            productCatRepo.saveAll(List.of(
                    new ProductCategory(null, "Quần Jean Nam"),
                    new ProductCategory(null, "Váy Công Sở Nữ"),
                    new ProductCategory(null, "Phụ kiện Da")
            ));
        }
        System.out.println(">>> Đã tách và khởi tạo dữ liệu mẫu thành công!");
    }
}