package com.university.erp2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NoteDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotNull(message = "Student ID cannot be null")
    private Long studentId;

    @NotNull(message = "Class schedule ID is required")
    private Long classScheduleId;

    @NotBlank(message = "Content cannot be empty")
    private String content;
}
