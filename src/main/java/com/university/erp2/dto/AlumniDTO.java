package com.university.erp2.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AlumniDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotNull(message = "Student ID is required")
    private Long studentId;

    private String graduationYear;
    private String currentJob;
    private String contactInfo;
}
