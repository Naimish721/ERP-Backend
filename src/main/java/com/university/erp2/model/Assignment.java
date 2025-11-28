package com.university.erp2.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Faculty faculty;

    @ManyToOne
    private ClassSchedule classSchedule;

    private String title;
    private String description;
    private LocalDate dueDate;
}
