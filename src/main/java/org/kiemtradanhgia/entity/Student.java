package org.kiemtradanhgia.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = "studentCode"),
        @UniqueConstraint(columnNames = "email")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Không được để trống")
    @Pattern(regexp = "SV\\d{4}", message = "Mã phải dạng SV1234")
    private String studentCode;

    @NotBlank
    @Size(min = 5, max = 100)
    private String fullName;

    @NotBlank
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank
    @Pattern(regexp = "CNTT|Kinh tế|Ngoại ngữ",
            message = "Chỉ chọn CNTT, Kinh tế hoặc Ngoại ngữ")
    private String major;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double gpa;
}