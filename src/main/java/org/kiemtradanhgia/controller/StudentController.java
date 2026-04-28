package org.kiemtradanhgia.controller;

import org.kiemtradanhgia.entity.Student;
import org.kiemtradanhgia.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            Model model) {

        List<Student> list = service.getAll(keyword);

        model.addAttribute("list", list);
        model.addAttribute("keyword", keyword);

        return "list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("student", new Student());
        return "form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model) {

        // check trùng studentCode
        if (service.existsByStudentCode(student.getStudentCode())) {
            result.rejectValue("studentCode", "error.student",
                    "Mã sinh viên đã tồn tại");
        }

        // check trùng email
        if (service.existsByEmail(student.getEmail())) {
            result.rejectValue("email", "error.student",
                    "Email đã tồn tại");
        }

        if (result.hasErrors()) return "form";

        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";
    }
}
