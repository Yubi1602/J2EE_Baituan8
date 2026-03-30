package com.example.Bai7_letranbaokha.service;


import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.model.Enrollment;
import com.example.Bai7_letranbaokha.model.Student;
import com.example.Bai7_letranbaokha.repository.CourseRepository;
import com.example.Bai7_letranbaokha.repository.EnrollmentRepository;
import com.example.Bai7_letranbaokha.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional // Đảm bảo tính toàn vẹn dữ liệu
    public String registerCourse(String username, Long courseId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Môn học không tồn tại"));

        // Kiểm tra xem đã đăng ký chưa
        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            return "Bạn đã đăng ký môn học này rồi!";
        }

        // Thực hiện đăng ký
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        // enroll_date sẽ tự sinh nhờ @PrePersist trong Entity Enrollment

        enrollmentRepository.save(enrollment);
        return "Đăng ký học phần thành công!";
    }

    public List<Enrollment> getMyCourses(String username) {
        Student student = studentRepository.findByUsername(username).orElse(null);
        return enrollmentRepository.findByStudent(student);
    }
}