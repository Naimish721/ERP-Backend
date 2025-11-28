package com.university.erp2.repository;

import com.university.erp2.model.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {
    List<ClassSchedule> findByBranchIdAndBatchAndSection(Long branchId, String batch, String section);
    List<ClassSchedule> findByFacultyId(Long facultyId);
    List<ClassSchedule> findByBranchIdAndBatchAndSectionAndStartTimeBetween(
            Long branchId, String batch, String section, LocalDateTime start, LocalDateTime end);
}
