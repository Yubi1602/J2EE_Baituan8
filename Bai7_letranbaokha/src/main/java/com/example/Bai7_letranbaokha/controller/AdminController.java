package com.example.Bai7_letranbaokha.controller;

import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class AdminController {
    private final CourseService courseService;

    // Đường dẫn gốc để lưu file
    private final String UPLOAD_DIR = "./uploads/";

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/course-add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Course course,
                       @RequestParam("imageFile") MultipartFile imageFile) {
        if (!imageFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                Path path = Paths.get(UPLOAD_DIR + fileName);
                Files.createDirectories(path.getParent());
                Files.write(path, imageFile.getBytes());
                course.setImage("/uploads/" + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        courseService.save(course);
        return "redirect:/courses"; // Nên redirect về danh sách môn học
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        return "admin/course-edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Course course,
                         @RequestParam("imageFile") MultipartFile imageFile) {
        // Lấy dữ liệu cũ từ DB để tránh mất dữ liệu (lecturer, category...)
        Course existingCourse = courseService.getById(course.getId());

        // Cập nhật các thông tin cơ bản từ Form vào đối tượng cũ
        existingCourse.setName(course.getName());
        existingCourse.setCredits(course.getCredits());
        existingCourse.setLecturer(course.getLecturer());

        if (!imageFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                Path path = Paths.get(UPLOAD_DIR + fileName);
                Files.createDirectories(path.getParent()); // Thêm dòng này cho chắc chắn
                Files.write(path, imageFile.getBytes());
                existingCourse.setImage("/uploads/" + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        courseService.save(existingCourse); // Lưu đối tượng đã được cập nhật đầy đủ
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        Course course = courseService.getById(id);

        if (course != null && course.getEnrollments() != null && !course.getEnrollments().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa môn đang có sinh viên học!");
            return "redirect:/courses";
        }

        courseService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Đã xóa học phần thành công!");
        return "redirect:/courses";
    }
}