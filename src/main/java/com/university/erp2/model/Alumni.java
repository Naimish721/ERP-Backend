package com.university.erp2.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Alumni {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    private String graduationYear;
    private String currentJob;
    private String contactInfo;
}
