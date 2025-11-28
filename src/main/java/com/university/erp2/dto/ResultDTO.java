package com.university.erp2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResultDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotBlank(message = "Course code is required")
    private String courseCode;

    @NotBlank(message = "Semester is required")
    private String semester;

    @PositiveOrZero(message = "Grade must be non-negative")
    private Double grade;
}
