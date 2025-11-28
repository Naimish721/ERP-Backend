package com.university.erp2.controller;

import com.university.erp2.dto.*;
import com.university.erp2.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@PreAuthorize("hasAuthority('STUDENT')")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/profile")
    public ResponseEntity<StudentDTO> getProfile() {
        return ResponseEntity.ok(studentService.getStudentProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<StudentDTO> updateProfile(@Valid @RequestBody StudentDTO studentDTO) {
        return ResponseEntity.ok(studentService.updateStudentProfile(studentDTO));
    }

    @GetMapping("/dues")
    public ResponseEntity<List<DueDTO>> getDues() {
        return ResponseEntity.ok(studentService.getDues());
    }

    @GetMapping("/results")
    public ResponseEntity<List<ResultDTO>> getResults() {
        return ResponseEntity.ok(studentService.getResults());
    }

    @GetMapping("/attendance")
    public ResponseEntity<List<AttendanceDTO>> getAttendance() {
        return ResponseEntity.ok(studentService.getAttendance());
    }

    @GetMapping("/notices")
    public ResponseEntity<List<NoticeDTO>> getNotices() {
        return ResponseEntity.ok(studentService.getNotices());
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<LeaveRequestDTO>> getStudentLeaves() {
        List<LeaveRequestDTO> leaves = studentService.getStudentLeaves();
        return ResponseEntity.ok(leaves);
    }

    @PostMapping("/leaves")
    public ResponseEntity<LeaveRequestDTO> applyLeave(@Valid @RequestBody LeaveRequestDTO leaveRequest) {
        return ResponseEntity.ok(studentService.applyLeave(leaveRequest));
    }

    @GetMapping("/alumni")
    public ResponseEntity<AlumniDTO> getAlumniDetails() {
        return ResponseEntity.ok(studentService.getAlumniDetails());
    }

    @GetMapping("/notes")
    public ResponseEntity<List<NoteDTO>> getNotes() {
        return ResponseEntity.ok(studentService.getNotes());
    }

    @PostMapping("/notes")
    public ResponseEntity<NoteDTO> addNote(@Valid @RequestBody NoteDTO noteDTO) {
        return ResponseEntity.ok(studentService.addNote(noteDTO));
    }

    @GetMapping("/classes")
    public ResponseEntity<List<ClassScheduleDTO>> getClasses(
            @RequestParam(required = false) Long branchId,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String section) {
        return ResponseEntity.ok(studentService.getClasses(branchId, batch, section));
    }

    @GetMapping("/assignments")
    public ResponseEntity<List<AssignmentDTO>> getAssignments() {
        return ResponseEntity.ok(studentService.getAssignments());
    }
}