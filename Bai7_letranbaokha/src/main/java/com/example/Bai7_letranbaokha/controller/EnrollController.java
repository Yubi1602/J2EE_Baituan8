package com.example.Bai7_letranbaokha.controller;

import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.model.Student;
import com.example.Bai7_letranbaokha.service.CourseService;
import com.example.Bai7_letranbaokha.service.StudentService;
import org.springframework.ui.Model;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class EnrollController {

    private final StudentService studentService;
    private final CourseService courseService;

    @PostMapping("/enroll/{id}")
    public String enrollCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        // 1. Lấy username của người đang đăng nhập
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        // 2. Tìm Student và Course tương ứng
        Student student = studentService.findByUsername(username);
        Course course = courseService.getById(id);

        if (course != null && student != null) {
            // 3. Thêm môn học vào danh sách của Student
            student.getEnrolledCourses().add(course);
            studentService.saveStudent(student); // Kha nhớ thêm/giữ hàm saveStudent cơ bản nhé

            redirectAttributes.addFlashAttribute("message", "Đăng ký môn học thành công!");
        }

        return "redirect:/";
    }
    @GetMapping("/my-courses")
    public String showMyCourses(Model model) {
        // 1. Lấy username của sinh viên đang đăng nhập
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        // 2. Tìm thông tin sinh viên kèm theo danh sách môn học
        Student student = studentService.findByUsername(username);

        // 3. Đưa danh sách môn học ra giao diện
        model.addAttribute("enrolledCourses", student.getEnrolledCourses());
        model.addAttribute("studentName", student.getUsername());

        return "my-courses";
    }
    @PostMapping("/unenroll/{id}")
    public String unenrollCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentService.findByUsername(username);
        Course course = courseService.getById(id);

        if (student != null && course != null) {
            // Xóa môn học khỏi tập hợp đã đăng ký
            student.getEnrolledCourses().remove(course);
            studentService.saveStudent(student); // Lưu lại thay đổi

            redirectAttributes.addFlashAttribute("message", "Đã hủy đăng ký môn '" + course.getName() + "' thành công!");
        }
        return "redirect:/my-courses";
    }
}