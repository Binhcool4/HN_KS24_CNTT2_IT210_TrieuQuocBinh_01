package org.kiemtradanhgia.service;

import org.kiemtradanhgia.entity.Student;
import org.springframework.data.domain.*;

import java.util.List;

public interface StudentService {
    List<Student> getAll(String keyword);
    Student save(Student s);
    Student getById(Long id);
    void delete(Long id);
    boolean existsByStudentCode(String code);
    boolean existsByEmail(String email);
}
