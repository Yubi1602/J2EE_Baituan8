package com.example.Bai7_letranbaokha.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "courses") // Nên đặt tên bảng rõ ràng
@Getter // Dùng Getter/Setter riêng biệt thay cho @Data đôi khi giúp Lombok chạy ổn định hơn
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder // Thêm cái này để sau này tạo object nhanh hơn
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên môn học không được để trống")
    private String name;

    private String image;

    @Min(value = 1, message = "Số tín chỉ phải lớn hơn 0")
    private Integer credits;

    private String lecturer;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;
}