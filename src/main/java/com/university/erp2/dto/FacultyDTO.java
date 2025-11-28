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
public class FacultyDTO {
    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotBlank(message = "Username is required")
    private String username;

    private String password;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotNull(message = "Branch Code is required")
    private String branchCode;

    @NotBlank(message = "Designation is required")
    private String designation;

    // Constructor without password for GET response
    public FacultyDTO(Long id, String username, String email, String branchCode, String designation) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.branchCode = branchCode;
        this.designation = designation;
        this.password = null;
    }

    public FacultyDTO (String username,String email,String designation) {
        this.username = username;
        this.email = email;
        this.designation = designation;
    }

}
