package com.university.erp2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DueDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotBlank(message = "Type is required")
    private String type;

    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotBlank(message = "Status is required")
    private String status;
}
