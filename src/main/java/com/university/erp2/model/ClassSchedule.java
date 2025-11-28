package com.university.erp2.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class ClassSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Faculty faculty;

    @ManyToOne
    private Branch branch;

    private String batch;
    private String section;
    private String courseCode;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;
}
