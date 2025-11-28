package com.university.erp2.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Faculty extends User {
    @ManyToOne
    private Branch branch;

    private String designation;
}
