package com.university.erp2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class AssignmentDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotNull(message = "Faculty ID is required")
    private Long facultyId;

    @NotNull(message = "Class schedule ID is required")
    private Long classScheduleId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Due date is required")
    private LocalDateTime dueDate;
}
