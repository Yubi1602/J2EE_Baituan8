package com.example.Bai7_letranbaokha;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 1. Bắt lỗi không tìm thấy trang (404)
    @ExceptionHandler(NoHandlerFoundException.class)
    public String handle404(NoHandlerFoundException ex, Model model) {
        model.addAttribute("errorMessage", "Trang bạn tìm kiếm không tồn tại!");
        return "error/404"; // Trỏ tới file templates/error/404.html
    }

    // 2. Bắt lỗi Logic hoặc Database (500)
    @ExceptionHandler(Exception.class)
    public String handleAllExceptions(Exception ex, Model model) {
        // In lỗi ra Console để Kha dễ debug
        ex.printStackTrace();

        model.addAttribute("errorMessage", "Đã có lỗi xảy ra: " + ex.getMessage());
        return "error/500"; // Trỏ tới file templates/error/500.html
    }

    // 3. Bắt lỗi riêng cho phần Khóa học/Sản phẩm nếu cần
    @ExceptionHandler(RuntimeException.class)
    public String handleRuntime(RuntimeException ex, Model model) {
        model.addAttribute("errorMessage", "Lỗi thực thi: " + ex.getMessage());
        return "error/error-general";
    }
}