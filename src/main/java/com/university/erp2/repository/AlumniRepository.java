package com.university.erp2.repository;

import com.university.erp2.model.Alumni;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlumniRepository extends JpaRepository<Alumni, Long> {
    Optional<Alumni> findByStudentId(Long studentId);
}
