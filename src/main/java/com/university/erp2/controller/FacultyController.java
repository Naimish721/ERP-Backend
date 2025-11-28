package com.university.erp2.controller;

import com.university.erp2.dto.*;
import com.university.erp2.service.FacultyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faculty")
@PreAuthorize("hasAuthority('FACULTY')")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @GetMapping("/profile")
    public ResponseEntity<FacultyDTO> getProfile() {
        return ResponseEntity.ok(facultyService.getFacultyProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<FacultyDTO> updateProfile(@Valid @RequestBody FacultyDTO facultyDTO) {
        return ResponseEntity.ok(facultyService.updateFacultyProfile(facultyDTO));
    }

    @GetMapping("/schedules")
    public ResponseEntity<List<ClassScheduleDTO>> getSchedules() {
        return ResponseEntity.ok(facultyService.getSchedules());
    }

    @PostMapping("/attendance")
    public ResponseEntity<AttendanceDTO> markAttendance(@Valid @RequestBody AttendanceDTO attendanceDTO) {
        return ResponseEntity.ok(facultyService.markAttendance(attendanceDTO));
    }

    @PostMapping("/assignments")
    public ResponseEntity<AssignmentDTO> createAssignment(@Valid @RequestBody AssignmentDTO assignmentDTO) {
        return ResponseEntity.ok(facultyService.createAssignment(assignmentDTO));
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<LeaveRequestDTO>> getFacultyLeaves() {
        List<LeaveRequestDTO> leaves = facultyService.getFacultyLeaves();
        return ResponseEntity.ok(leaves);
    }

    @PostMapping("/leaves")
    public ResponseEntity<LeaveRequestDTO> applyLeave(@Valid @RequestBody LeaveRequestDTO leaveRequest) {
        return ResponseEntity.ok(facultyService.applyLeave(leaveRequest));
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> searchStudents(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String branchCode,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String section) {
        return ResponseEntity.ok(facultyService.searchStudents(query, branchCode, batch, section));
    }
}