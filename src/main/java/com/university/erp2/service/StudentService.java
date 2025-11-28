package com.university.erp2.service;

import com.university.erp2.dto.*;
import com.university.erp2.model.*;
import com.university.erp2.repository.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DueRepository dueRepository;
    private final ResultRepository resultRepository;
    private final AttendanceRepository attendanceRepository;
    private final NoticeRepository noticeRepository;
    private final LeaveRepository leaveRepository;
    private final AlumniRepository alumniRepository;
    private final NoteRepository noteRepository;
    private final ClassScheduleRepository classScheduleRepository;
    private final AssignmentRepository assignmentRepository;

    public StudentService(StudentRepository studentRepository, DueRepository dueRepository,
                          ResultRepository resultRepository, AttendanceRepository attendanceRepository,
                          NoticeRepository noticeRepository, LeaveRepository leaveRepository,
                          AlumniRepository alumniRepository, NoteRepository noteRepository,
                          ClassScheduleRepository classScheduleRepository, AssignmentRepository assignmentRepository) {
        this.studentRepository = studentRepository;
        this.dueRepository = dueRepository;
        this.resultRepository = resultRepository;
        this.attendanceRepository = attendanceRepository;
        this.noticeRepository = noticeRepository;
        this.leaveRepository = leaveRepository;
        this.alumniRepository = alumniRepository;
        this.noteRepository = noteRepository;
        this.classScheduleRepository = classScheduleRepository;
        this.assignmentRepository = assignmentRepository;
    }

    public StudentDTO getStudentProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return new StudentDTO(student.getId(), student.getUsername(), student.getEmail(),
                student.getRollNumber(), student.getBranch().getCode(), student.getBatch(), student.getSection());
    }

    public StudentDTO updateStudentProfile(StudentDTO studentDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.setEmail(studentDTO.getEmail());
        student.setRollNumber(studentDTO.getRollNumber());
        // Update branch, batch, section if allowed
        studentRepository.save(student);
        return studentDTO;
    }

    public List<DueDTO> getDues() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return dueRepository.findByStudentId(student.getId()).stream()
                .map(due -> new DueDTO(due.getId(), due.getStudent().getId(), due.getType(), due.getAmount(), due.getStatus()))
                .collect(Collectors.toList());
    }

    public List<ResultDTO> getResults() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return resultRepository.findByStudentId(student.getId()).stream()
                .map(result -> new ResultDTO(result.getId(), result.getStudent().getId(), result.getCourseCode(), result.getSemester(), result.getGrade()))
                .collect(Collectors.toList());
    }

    public List<AttendanceDTO> getAttendance() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return attendanceRepository.findByStudentId(student.getId()).stream()
                .map(attendance -> new AttendanceDTO(attendance.getId(), attendance.getStudent().getId(),
                        attendance.getClassSchedule().getId(), attendance.getDate(), attendance.getStatus()))
                .collect(Collectors.toList());
    }

    public List<NoticeDTO> getNotices() {
        return noticeRepository.findAllByOrderByPostedAtDesc().stream()
                .map(notice -> new NoticeDTO(notice.getId(), notice.getTitle(), notice.getContent(),
                        notice.getPostedAt(), notice.getPostedBy().getId()))
                .collect(Collectors.toList());
    }

    public List<LeaveRequestDTO> getStudentLeaves() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return leaveRepository.findByUserId(student.getId()).stream()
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
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Leave leave = new Leave();
        leave.setUser(student);
        leave.setStartDate(leaveRequest.getStartDate());
        leave.setEndDate(leaveRequest.getEndDate());
        leave.setReason(leaveRequest.getReason());
        leave.setStatus("PENDING");
        leaveRepository.save(leave);
        return leaveRequest;
    }

    public AlumniDTO getAlumniDetails() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Alumni alumni = alumniRepository.findByStudentId(student.getId())
                .orElseThrow(() -> new RuntimeException("Alumni details not found"));
        return new AlumniDTO(alumni.getId(), alumni.getStudent().getId(), alumni.getGraduationYear(),
                alumni.getCurrentJob(), alumni.getContactInfo());
    }

    public List<NoteDTO> getNotes() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return noteRepository.findByStudentId(student.getId()).stream()
                .map(note -> new NoteDTO(note.getId(), note.getStudent().getId(), note.getClassSchedule().getId(), note.getContent()))
                .collect(Collectors.toList());
    }

    public NoteDTO addNote(NoteDTO noteDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        ClassSchedule schedule = classScheduleRepository.findById(noteDTO.getClassScheduleId())
                .orElseThrow(() -> new RuntimeException("Class schedule not found"));
        Note note = new Note();
        note.setStudent(student);
        note.setClassSchedule(schedule);
        note.setContent(noteDTO.getContent());
        noteRepository.save(note);
        return noteDTO;
    }

    public List<ClassScheduleDTO> getClasses(Long branchId, String batch, String section) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Use student's branch, batch, section if parameters are not provided
        branchId = branchId != null ? branchId : student.getBranch().getId();
        batch = batch != null ? batch : student.getBatch();
        section = section != null ? section : student.getSection();

        List<ClassSchedule> schedules = classScheduleRepository.findByBranchIdAndBatchAndSection(branchId, batch, section);

        return schedules.stream()
                .map(s -> new ClassScheduleDTO(
                        s.getId(),
                        s.getFaculty().getUsername(),             // ✅ Added facultyName
                        s.getBranch().getId(),
                        s.getBranch().getCode(),              // ✅ branchCode
                        s.getBatch(),
                        s.getSection(),
                        s.getCourseCode(),
                        s.getStartTime(),
                        s.getEndTime(),
                        s.getLocation()
                ))
                .collect(Collectors.toList());
    }


    public List<AssignmentDTO> getAssignments() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        List<ClassSchedule> schedules = classScheduleRepository.findByBranchIdAndBatchAndSection(
                student.getBranch().getId(), student.getBatch(), student.getSection());
        return schedules.stream()
                .flatMap(s -> assignmentRepository.findByClassScheduleId(s.getId()).stream())
                .map(a -> new AssignmentDTO(a.getId(), a.getFaculty().getId(), a.getClassSchedule().getId(),
                        a.getTitle(), a.getDescription(), a.getDueDate().atStartOfDay()))
                .collect(Collectors.toList());
    }
}
