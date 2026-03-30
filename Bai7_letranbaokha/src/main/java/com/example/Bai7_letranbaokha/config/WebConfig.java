package com.example.Bai7_letranbaokha.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 1. Giữ nguyên cấu hình mặc định cho thư mục static (CSS, JS, Images nội bộ)
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/");

        // 2. Cấu hình cho thư mục upload ảnh bên ngoài
        Path uploadDir = Paths.get("./uploads");
        String uploadPath = uploadDir.toFile().getAbsolutePath();

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:/" + uploadPath + "/");
    }
}