package com.university.erp2.repository;

import com.university.erp2.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
    List<Student> findByBranchCodeAndBatchAndSection(String branchCode, String batch, String section);
}
