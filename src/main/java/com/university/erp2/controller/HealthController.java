package com.university.erp2.controller;

import com.university.erp2.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    private final UserRepository userRepository;

    public HealthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseEntity<String> healthCheck() {
        long userCount = userRepository.count();
        return ResponseEntity.ok("Server is up and running. Users in database: " + userCount);
    }
}
