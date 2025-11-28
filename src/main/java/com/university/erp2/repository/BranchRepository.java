package com.university.erp2.repository;

import com.university.erp2.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    @Query("SELECT b FROM Branch b WHERE LOWER(b.code) = LOWER(:code)")
    Optional<Branch> findByCode(String code);
}
