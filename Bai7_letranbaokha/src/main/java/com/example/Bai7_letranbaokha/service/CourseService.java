package com.example.Bai7_letranbaokha.service;


import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // Lombok tự động tạo Constructor để Inject Repository
public class CourseService {
    private final CourseRepository courseRepository;

    // Lấy toàn bộ danh sách (giữ lại theo code cũ của Kha)
    public List<Course> getAll() {
        return courseRepository.findAll();
    }

    // YÊU CẦU CÂU 1: Phương thức lấy danh sách có phân trang
    public Page<Course> getAllPaginated(int pageNo, int pageSize) {
        // Pageable trong Spring tính từ trang 0, nên ta lấy pageNo - 1
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
        return courseRepository.findAll(pageable);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy môn học"));
    }
    public List<Course> searchByName(String keyword) {
        return courseRepository.findByNameContainingIgnoreCase(keyword);
    }

    // Thêm vào CourseService.java
    public void save(Course course) {
        courseRepository.save(course);
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }

    public Course getById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public List<Course> getAllCourses() {
        return this.getAll();
    }
}