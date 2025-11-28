package com.university.erp2.repository;

import com.university.erp2.model.Due;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DueRepository extends JpaRepository<Due, Long> {
    List<Due> findByStudentId(Long studentId);
}
