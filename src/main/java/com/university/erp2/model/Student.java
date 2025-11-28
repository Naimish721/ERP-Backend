package com.university.erp2.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Student extends User {
    private String rollNumber;

    @ManyToOne
    private Branch branch;

    private String batch;
    private String section;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private Alumni alumni;
}
