package com.example.Bai7_letranbaokha.service;

import com.example.Bai7_letranbaokha.model.Role;
import com.example.Bai7_letranbaokha.model.Student;
import com.example.Bai7_letranbaokha.repository.RoleRepository;
import com.example.Bai7_letranbaokha.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    /**
     * Hàm dùng để đăng ký mới sinh viên kèm mã hóa mật khẩu và gán quyền mặc định.
     */
    @Transactional
    public void registerStudent(Student student) {
        // 1. Mã hóa mật khẩu trước khi lưu
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // 2. Xác định Role dựa trên username (Logic đặc biệt cho Admin)
        String roleName = student.getUsername().equalsIgnoreCase("admin") ? "ADMIN" : "STUDENT";

        Role role = roleRepository.findByName(roleName);

        // Nếu trong DB chưa có Role này thì tự tạo mới để tránh lỗi NullPointerException
        if (role == null) {
            role = new Role();
            role.setName(roleName);
            role = roleRepository.save(role);
        }

        // 3. Gán quyền và lưu vào Database
        student.setRoles(Collections.singleton(role));
        studentRepository.save(student);
    }

    /**
     * Hàm lưu sinh viên trực tiếp (Dùng cho EnrollController hoặc cập nhật thông tin).
     */
    @Transactional
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    /**
     * Tìm kiếm sinh viên theo Username.
     */
    public Student findByUsername(String username) {
        return studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên: " + username));
    }
}