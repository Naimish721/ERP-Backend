package com.university.erp2.controller;

import com.university.erp2.dto.*;
import com.university.erp2.model.Notice;
import com.university.erp2.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/students")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO studentDTO) {
        StudentDTO createdStudent = adminService.createStudent(studentDTO);
        return ResponseEntity.ok(createdStudent);
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @RequestBody StudentDTO studentDTO) {
        StudentDTO updatedStudent = adminService.updateStudent(id, studentDTO);
        return ResponseEntity.ok(updatedStudent);
    }

    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> getStudents(
            @RequestParam(required = false) String branchCode,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String section) {
        List<StudentDTO> students = adminService.getStudentsByBranchBatchSection(branchCode, batch, section);
        return ResponseEntity.ok(students);
    }

    @GetMapping("/students/search")
    public ResponseEntity<List<StudentDTO>> searchStudentsForAdmin(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String branchCode,
            @RequestParam(required = false) String batch,
            @RequestParam(required = false) String section) {

        List<StudentDTO> result = adminService.searchStudents(query, branchCode, batch, section);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/faculty")
    public ResponseEntity<FacultyDTO> createFaculty(@RequestBody FacultyDTO facultyDTO) {
        FacultyDTO createdFaculty = adminService.createFaculty(facultyDTO);
        return ResponseEntity.ok(createdFaculty);
    }

    @GetMapping("/faculty")
    public ResponseEntity<List<FacultyDTO>> getAllFaculty(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String designation) {
        FacultyDTO searchDTO = new FacultyDTO(username, email, designation);
        List<FacultyDTO> faculty = adminService.getAllFaculty(searchDTO);
        return ResponseEntity.ok(faculty);
    }

    @PutMapping("/faculty/{id}")
    public ResponseEntity<FacultyDTO> updateFaculty(@PathVariable Long id, @RequestBody FacultyDTO facultyDTO) {
        FacultyDTO updatedFaculty = adminService.updateFaculty(id, facultyDTO);
        return ResponseEntity.ok(updatedFaculty);
    }

    @GetMapping("/schedules")
    public ResponseEntity<List<ClassScheduleDTO>> getAllSchedules() {
        List<ClassScheduleDTO> schedules = adminService.getSchedules();
        return ResponseEntity.ok(schedules);
    }

    @PostMapping("/schedules")
    public ResponseEntity<ClassScheduleDTO> createSchedule(@RequestBody ClassScheduleDTO scheduleDTO) {
        ClassScheduleDTO createdSchedule = adminService.createSchedule(scheduleDTO);
        return ResponseEntity.ok(createdSchedule);
    }

    @PutMapping("/schedules/{id}")
    public ResponseEntity<ClassScheduleDTO> updateSchedule(
            @PathVariable Long id,
            @RequestBody ClassScheduleDTO scheduleDTO
    ) {
        ClassScheduleDTO updatedSchedule = adminService.updateSchedule(id, scheduleDTO);
        return ResponseEntity.ok(updatedSchedule);
    }

    @DeleteMapping("/schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        adminService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/notices")
    public ResponseEntity<NoticeDTO> createNotice(@RequestBody NoticeDTO noticeDTO) {
        System.out.println("here");
        NoticeDTO createdNotice = adminService.createNotice(noticeDTO);
        return ResponseEntity.ok(createdNotice);
    }

    @GetMapping("/notices")
    public ResponseEntity<List<NoticeDTO>> getAllNotices() {
        List<NoticeDTO> notices = adminService.getAllNotices();
        return ResponseEntity.ok(notices);
    }

    @GetMapping("/notices/{id}")
    public ResponseEntity<NoticeDTO> getNoticeById(@PathVariable Long id) {
        NoticeDTO notice = adminService.getNoticeById(id);
        return ResponseEntity.ok(notice);
    }

    @PutMapping("/notices/{id}")
    public ResponseEntity<NoticeDTO> updateNotice(@PathVariable Long id, @RequestBody NoticeDTO noticeDTO) {
        NoticeDTO updatedNotice = adminService.updateNotice(id, noticeDTO);
        return ResponseEntity.ok(updatedNotice);
    }

    @DeleteMapping("/notices/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {
        adminService.deleteNotice(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/leaves")
    public ResponseEntity<List<LeaveRequestDTO>> getAllLeaves() {
        List<LeaveRequestDTO> leaves = adminService.getAllLeaves();
        return ResponseEntity.ok(leaves);
    }

    @PutMapping("/leaves/{id}")
    public ResponseEntity<LeaveRequestDTO> approveLeave(@PathVariable Long id, @RequestBody LeaveRequestDTO leaveRequest) {
        LeaveRequestDTO updatedLeave = adminService.approveLeave(id, leaveRequest);
        return ResponseEntity.ok(updatedLeave);
    }

    @PostMapping("/branches")
    public ResponseEntity<BranchDTO> createBranch(@RequestBody BranchDTO branchDTO) {
        BranchDTO createdBranch = adminService.createBranch(branchDTO);
        return ResponseEntity.ok(createdBranch);
    }

    @GetMapping("/branches")
    public ResponseEntity<List<BranchDTO>> getAllBranches() {
        List<BranchDTO> branches = adminService.getAllBranches();
        return ResponseEntity.ok(branches);
    }
}
