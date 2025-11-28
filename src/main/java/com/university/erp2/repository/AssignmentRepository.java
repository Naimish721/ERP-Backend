package com.university.erp2.repository;

import com.university.erp2.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByClassScheduleId(Long classScheduleId);
    List<Assignment> findByFacultyId(Long facultyId);
}
