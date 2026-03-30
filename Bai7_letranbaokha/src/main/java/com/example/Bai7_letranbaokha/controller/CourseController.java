package com.example.Bai7_letranbaokha.controller;

import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.model.Student;
import com.example.Bai7_letranbaokha.service.CourseService;
import com.example.Bai7_letranbaokha.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/courses") // Quản lý toàn bộ đường dẫn bắt đầu bằng /courses
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final StudentService studentService;

    // Hiển thị danh sách có phân trang
    @GetMapping
    public String list(Model model, @RequestParam(name = "page", defaultValue = "1") int pageNo) {
        int pageSize = 6;
        Page<Course> page = courseService.getAllPaginated(pageNo, pageSize);

        model.addAttribute("courses", page.getContent());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("currentPage", pageNo);

        // Logic kiểm tra môn đã đăng ký
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            boolean isStudent = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("STUDENT"));
            if (isStudent) {
                try {
                    String username = auth.getName();
                    Student student = studentService.findByUsername(username);
                    List<Long> enrolledCourseIds = student.getEnrolledCourses().stream()
                            .map(Course::getId)
                            .collect(Collectors.toList());
                    model.addAttribute("enrolledCourseIds", enrolledCourseIds);
                } catch (Exception e) {}
            }
        }
        return "course/course-list";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("courses", courseService.searchByName(keyword));
        model.addAttribute("totalPages", 0);
        return "course/course-list";
    }
}