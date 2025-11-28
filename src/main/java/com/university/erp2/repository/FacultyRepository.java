package com.university.erp2.repository;

import com.university.erp2.model.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    Optional<Faculty> findByUsername(String username);

    List<Faculty> findByUsernameContainingIgnoreCaseAndEmailContainingIgnoreCaseAndDesignationContainingIgnoreCase(
            String username, String email, String designation);
}
