package com.example.Bai7_letranbaokha.repository;


import com.example.Bai7_letranbaokha.model.Course;
import com.example.Bai7_letranbaokha.model.Enrollment;
import com.example.Bai7_letranbaokha.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    boolean existsByStudentAndCourse(Student student, Course course);
}