package org.kiemtradanhgia.repository;


import org.kiemtradanhgia.entity.Student;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByStudentCode(String studentCode);
    boolean existsByEmail(String email);

    List<Student> findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(
            String name, String code);
}