package com.university.erp2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Roll number is required")
    private String rollNumber;

    @NotBlank(message = "Branch code is required")
    private String branchCode;

    @NotBlank(message = "Batch is required")
    private String batch;

    @NotBlank(message = "Section is required")
    private String section;

    // Constructor without password (for GET operations)
    public StudentDTO(Long id, String username, String email, String rollNumber,
                      String branchCode, String batch, String section) {
        this.id = id;
        this.username = username;
        this.password = null;
        this.email = email;
        this.rollNumber = rollNumber;
        this.branchCode = branchCode;
        this.batch = batch;
        this.section = section;
    }
}
