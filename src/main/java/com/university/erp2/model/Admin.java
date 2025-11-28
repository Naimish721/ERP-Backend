package com.university.erp2.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Admin extends User {
    private String position;
}
