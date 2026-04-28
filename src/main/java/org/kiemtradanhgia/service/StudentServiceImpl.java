package org.kiemtradanhgia.service;

import org.kiemtradanhgia.entity.Student;
import org.kiemtradanhgia.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    @Override
    public List<Student> getAll(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return repo.findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(
                    keyword, keyword);
        }
        return repo.findAll();
    }

    @Override
    public Student save(Student s) {
        return repo.save(s);
    }

    @Override
    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public boolean existsByStudentCode(String code) {
        return repo.existsByStudentCode(code);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }
}
