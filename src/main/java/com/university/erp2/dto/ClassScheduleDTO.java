package com.university.erp2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassScheduleDTO {

    private Long id;

    private String facultyName;

    private Long branchId; // Optional for responses

    @NotBlank(message = "Branch code is required")
    private String branchCode; // 👈 This is what frontend will send/receive

    @NotBlank(message = "Batch is required")
    private String batch;

    @NotBlank(message = "Section is required")
    private String section;

    private String courseCode;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    @NotNull(message = "End time is required")
    private LocalDateTime endTime;

    private String location;
}

