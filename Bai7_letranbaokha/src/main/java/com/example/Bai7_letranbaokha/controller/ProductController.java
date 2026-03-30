package com.example.Bai7_letranbaokha.controller;

import com.example.Bai7_letranbaokha.model.Product;
import com.example.Bai7_letranbaokha.service.ProductCategoryService;
import com.example.Bai7_letranbaokha.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductCategoryService productCategoryService;

    // ĐÃ CẬP NHẬT: Thêm các RequestParam cho Search, Filter, Sort
    @GetMapping
    public String listProducts(Model model,
                               @RequestParam(defaultValue = "1") int page,
                               @RequestParam(required = false) String keyword,
                               @RequestParam(required = false) Long categoryId,
                               @RequestParam(defaultValue = "price") String sortField,
                               @RequestParam(defaultValue = "asc") String sortDir) {

        int pageSize = 5; // Yêu cầu: Mỗi trang hiển thị 5 sản phẩm

        // Gọi service đã cập nhật
        Page<Product> productPage = productService.getAllProducts(page, pageSize, keyword, categoryId, sortField, sortDir);

        // Đẩy danh sách sản phẩm và thông tin phân trang lên view
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());

        // Đẩy các tham số tìm kiếm/lọc/sắp xếp lên view để duy trì trạng thái trên giao diện
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc"); // Dùng để đảo chiều khi click vào tiêu đề cột

        // Truyền danh sách categories để hiển thị trong Dropdown lọc
        model.addAttribute("categories", productCategoryService.getAll());

        return "product/product-list";
    }
    // Dành cho User (Khách hàng) - Hiển thị giao diện cửa hàng dạng lưới
    @GetMapping("/store")
    public String store(Model model,
                        @RequestParam(defaultValue = "1") int page,
                        @RequestParam(required = false) String keyword,
                        @RequestParam(required = false) Long categoryId,
                        @RequestParam(defaultValue = "price") String sortField,
                        @RequestParam(defaultValue = "asc") String sortDir) {

        // Mỗi trang ở Grid view hiển thị 8 sản phẩm cho đẹp
        int pageSize = 8;

        Page<Product> productPage = productService.getAllProducts(page, pageSize, keyword, categoryId, sortField, sortDir);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("categories", productCategoryService.getAll());

        // Trả về file HTML mới tạo
        return "product/store";
    }

    // --- CÁC HÀM BÊN DƯỚI GIỮ NGUYÊN ---

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", productCategoryService.getAll());
        return "product/product-add";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult result,
                             @RequestParam("imageFile") MultipartFile imageFile,
                             Model model) throws IOException {
        if (result.hasErrors()) {
            model.addAttribute("categories", productCategoryService.getAll());
            return "product/product-add";
        }

        if (!imageFile.isEmpty()) {
// Thay thế khoảng trắng bằng dấu gạch ngang để URL luôn hợp lệ
            String originalFilename = imageFile.getOriginalFilename().replaceAll("\\s+", "-");
            String fileName = System.currentTimeMillis() + "_" + originalFilename;            Path uploadPath = Paths.get("uploads/");
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

            Path filePath = uploadPath.resolve(fileName);
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            product.setImage("/uploads/" + fileName);
        } else {
            product.setImage("/images/no-image.png");
        }

        productService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        model.addAttribute("categories", productCategoryService.getAll());
        return "product/product-edit";
    }

    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("product") Product product,
                                BindingResult result,
                                @RequestParam("imageFile") MultipartFile imageFile,
                                Model model) throws IOException {
        if (result.hasErrors()) {
            model.addAttribute("categories", productCategoryService.getAll());
            return "product/product-edit";
        }

        Product existingProduct = productService.getProductById(id);

        if (!imageFile.isEmpty()) {
// Thay thế khoảng trắng bằng dấu gạch ngang để URL luôn hợp lệ
            String originalFilename = imageFile.getOriginalFilename().replaceAll("\\s+", "-");
            String fileName = System.currentTimeMillis() + "_" + originalFilename;            Path uploadPath = Paths.get("uploads/");
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            product.setImage("/uploads/" + fileName);
        } else {
            product.setImage(existingProduct.getImage());
        }

        product.setId(id);
        productService.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}