package com.university.erp2.service;

import com.university.erp2.dto.*;
import com.university.erp2.model.*;
import com.university.erp2.repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;
    private final ClassScheduleRepository classScheduleRepository;
    private final AttendanceRepository attendanceRepository;
    private final AssignmentRepository assignmentRepository;
    private final LeaveRepository leaveRepository;
    private final StudentRepository studentRepository;

    public FacultyService(FacultyRepository facultyRepository, ClassScheduleRepository classScheduleRepository,
                          AttendanceRepository attendanceRepository, AssignmentRepository assignmentRepository,
                          LeaveRepository leaveRepository, StudentRepository studentRepository) {
        this.facultyRepository = facultyRepository;
        this.classScheduleRepository = classScheduleRepository;
        this.attendanceRepository = attendanceRepository;
        this.assignmentRepository = assignmentRepository;
        this.leaveRepository = leaveRepository;
        this.studentRepository = studentRepository;
    }

    public FacultyDTO getFacultyProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        return new FacultyDTO(
                faculty.getId(),
                faculty.getUsername(),
                null, // Don't return password
                faculty.getEmail(),
                faculty.getBranch().getCode(),
                faculty.getDesignation()
        );
    }

    public FacultyDTO updateFacultyProfile(FacultyDTO facultyDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        faculty.setEmail(facultyDTO.getEmail());
        faculty.setDesignation(facultyDTO.getDesignation());
        facultyRepository.save(faculty);
        return facultyDTO;
    }

    public List<ClassScheduleDTO> getSchedules() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        return classScheduleRepository.findByFacultyId(faculty.getId()).stream()
                .map(s -> new ClassScheduleDTO(
                        s.getId(),
                        s.getFaculty().getUsername(),
                        s.getBranch().getId(),
                        s.getBranch().getCode(),     // ✅ Fix added here
                        s.getBatch(),
                        s.getSection(),
                        s.getCourseCode(),
                        s.getStartTime(),
                        s.getEndTime(),
                        s.getLocation()
                ))
                .collect(Collectors.toList());
    }


    public AttendanceDTO markAttendance(AttendanceDTO attendanceDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        ClassSchedule schedule = classScheduleRepository.findById(attendanceDTO.getClassScheduleId())
                .orElseThrow(() -> new RuntimeException("Class schedule not found"));
        if (!schedule.getFaculty().getId().equals(faculty.getId())) {
            throw new RuntimeException("Faculty not authorized for this class");
        }
        Student student = studentRepository.findById(attendanceDTO.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setClassSchedule(schedule);
        attendance.setDate(attendanceDTO.getDate());
        attendance.setStatus(attendanceDTO.getStatus());
        attendanceRepository.save(attendance);
        return attendanceDTO;
    }

    public AssignmentDTO createAssignment(AssignmentDTO assignmentDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        ClassSchedule schedule = classScheduleRepository.findById(assignmentDTO.getClassScheduleId())
                .orElseThrow(() -> new RuntimeException("Class schedule not found"));
        if (!schedule.getFaculty().getId().equals(faculty.getId())) {
            throw new RuntimeException("Faculty not authorized for this class");
        }
        Assignment assignment = new Assignment();
        assignment.setFaculty(faculty);
        assignment.setClassSchedule(schedule);
        assignment.setTitle(assignmentDTO.getTitle());
        assignment.setDescription(assignmentDTO.getDescription());
        assignment.setDueDate(LocalDate.from(assignmentDTO.getDueDate()));
        assignmentRepository.save(assignment);
        return assignmentDTO;
    }

    public List<LeaveRequestDTO> getFacultyLeaves() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        return leaveRepository.findByUserId(faculty.getId()).stream()
                .map(leave -> new LeaveRequestDTO(
                        leave.getId(),
                        leave.getUser().getId(),
                        leave.getStartDate(),
                        leave.getEndDate(),
                        leave.getReason(),
                        leave.getStatus()
                ))
                .collect(Collectors.toList());
    }

    public LeaveRequestDTO applyLeave(LeaveRequestDTO leaveRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        Leave leave = new Leave();
        leave.setUser(faculty);
        leave.setStartDate(leaveRequest.getStartDate());
        leave.setEndDate(leaveRequest.getEndDate());
        leave.setReason(leaveRequest.getReason());
        leave.setStatus("PENDING");
        leaveRepository.save(leave);
        return leaveRequest;
    }

    public List<StudentDTO> searchStudents(String query, String branchCode, String batch, String section) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Faculty faculty = facultyRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        // Use provided branchId or fallback to faculty's branch
        String effectiveBranchId = (branchCode != null) ? branchCode : faculty.getBranch().getCode();

        // Get students from repository
        List<Student> students = studentRepository.findByBranchCodeAndBatchAndSection(
                effectiveBranchId, batch, section);

        // Filter based on query
        if (query != null && !query.isEmpty()) {
            students = students.stream()
                    .filter(s -> s.getUsername().toLowerCase().contains(query.toLowerCase()) ||
                            s.getRollNumber().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
        }

        // Convert to DTO with branch name and code
        return students.stream()
                .map(s -> new StudentDTO(
                        s.getId(),
                        s.getUsername(),
                        null,
                        s.getEmail(),
                        s.getRollNumber(),
                        s.getBranch().getCode(), // ✅ returning branch code
                        s.getBatch(),
                        s.getSection()))
                .collect(Collectors.toList());
    }

}