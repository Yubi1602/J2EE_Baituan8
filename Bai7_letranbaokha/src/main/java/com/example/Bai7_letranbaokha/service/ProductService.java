package com.example.Bai7_letranbaokha.service;

import com.example.Bai7_letranbaokha.model.Product;
import com.example.Bai7_letranbaokha.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Cập nhật hàm getAllProducts để hỗ trợ Search, Filter, Sort và Pagination
    public Page<Product> getAllProducts(int pageNo, int pageSize, String keyword, Long categoryId, String sortField, String sortDir) {
        // Xử lý logic sắp xếp (Tăng dần hoặc Giảm dần)
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();

        // Tạo đối tượng Pageable bao gồm cả số trang, số lượng và sắp xếp
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort);

        // Gọi hàm từ Repository
        return productRepository.searchAndFilterProducts(keyword, categoryId, pageable);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không thấy sản phẩm"));
    }

    @Transactional
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không thể xóa. Không tìm thấy sản phẩm với ID: " + id);
        }
        productRepository.deleteById(id);
    }
}