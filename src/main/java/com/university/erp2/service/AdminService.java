package com.university.erp2.service;

import com.university.erp2.dto.*;
import com.university.erp2.model.*;
import com.university.erp2.repository.*;
import com.university.erp2.util.Role;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final AdminRepository adminRepository;
    private final BranchRepository branchRepository;
    private final ClassScheduleRepository classScheduleRepository;
    private final NoticeRepository noticeRepository;
    private final LeaveRepository leaveRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository, StudentRepository studentRepository,
                        FacultyRepository facultyRepository, AdminRepository adminRepository,
                        BranchRepository branchRepository, ClassScheduleRepository classScheduleRepository,
                        NoticeRepository noticeRepository, LeaveRepository leaveRepository,
                        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.adminRepository = adminRepository;
        this.branchRepository = branchRepository;
        this.classScheduleRepository = classScheduleRepository;
        this.noticeRepository = noticeRepository;
        this.leaveRepository = leaveRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<FacultyDTO> getAllFaculty(FacultyDTO searchDTO) {
        List<Faculty> facultyList;

        // If no search parameters are provided, fetch all faculty
        if (searchDTO == null || (searchDTO.getUsername() == null && searchDTO.getEmail() == null && searchDTO.getDesignation() == null)) {
            facultyList = facultyRepository.findAll();
        } else {
            // Search based on provided parameters
            String name = searchDTO.getUsername() != null ? searchDTO.getUsername().trim().toLowerCase() : null;
            String email = searchDTO.getEmail() != null ? searchDTO.getEmail().trim().toLowerCase() : null;
            String designation = searchDTO.getDesignation() != null ? searchDTO.getDesignation().trim().toLowerCase() : null;

            facultyList = facultyRepository.findByUsernameContainingIgnoreCaseAndEmailContainingIgnoreCaseAndDesignationContainingIgnoreCase(name, email, designation);
        }

        return facultyList.stream()
                .map(f -> new FacultyDTO(
                        f.getId(),
                        f.getUsername(),
                        null,
                        f.getEmail(),
                        f.getBranch().getCode(),
                        f.getDesignation()
                ))
                .collect(Collectors.toList());
    }

    public StudentDTO createStudent(StudentDTO studentDTO) {
        Branch branch = branchRepository.findByCode(studentDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        Student student = new Student();
        student.setUsername(studentDTO.getUsername());
        student.setPassword(passwordEncoder.encode(studentDTO.getPassword())); // Set encoded password
        student.setEmail(studentDTO.getEmail());
        student.setRole(Role.STUDENT);
        student.setRollNumber(studentDTO.getRollNumber());
        student.setBranch(branch);
        student.setBatch(studentDTO.getBatch());
        student.setSection(studentDTO.getSection());

        Student savedStudent = studentRepository.save(student);

        return new StudentDTO(
                savedStudent.getId(),
                savedStudent.getUsername(),
                null, // Do not return password in response
                savedStudent.getEmail(),
                savedStudent.getRollNumber(),
                savedStudent.getBranch().getCode(), // ✅ Use branchCode instead of ID
                savedStudent.getBatch(),
                savedStudent.getSection()
        );

    }


    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Branch branch = branchRepository.findByCode(studentDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        student.setEmail(studentDTO.getEmail());
        student.setRollNumber(studentDTO.getRollNumber());
        student.setBranch(branch);
        student.setBatch(studentDTO.getBatch());
        student.setSection(studentDTO.getSection());

        // Update password only if it's not null or empty
        if (studentDTO.getPassword() != null && !studentDTO.getPassword().isBlank()) {
            student.setPassword(passwordEncoder.encode(studentDTO.getPassword()));
        }

        studentRepository.save(student);

        return new StudentDTO(
                student.getId(),
                student.getUsername(),
                null, // Don't return password
                student.getEmail(),
                student.getRollNumber(),
                student.getBranch().getCode(), // ✅ use branchCode instead of ID
                student.getBatch(),
                student.getSection()
        );
    }



    public List<StudentDTO> getStudentsByBranchBatchSection(String branchCode, String batch, String section) {
        List<Student> students;

        if (branchCode != null && batch != null && section != null) {
            Branch branch = branchRepository.findByCode(branchCode)
                    .orElseThrow(() -> new RuntimeException("Branch not found"));

            students = studentRepository.findByBranchCodeAndBatchAndSection(branch.getCode(), batch, section);
        } else {
            students = studentRepository.findAll();
        }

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

    public List<StudentDTO> searchStudents(String query, String branchCode, String batch, String section) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        // Get students from repository
        List<Student> students = studentRepository.findByBranchCodeAndBatchAndSection(
                branchCode, batch, section);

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


    public FacultyDTO createFaculty(FacultyDTO facultyDTO) {
        System.out.println(facultyDTO);
        Branch branch = branchRepository.findByCode(facultyDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        Faculty faculty = new Faculty();
        faculty.setUsername(facultyDTO.getUsername());
        faculty.setPassword(passwordEncoder.encode(facultyDTO.getPassword()));
        faculty.setEmail(facultyDTO.getEmail());
        faculty.setRole(Role.FACULTY);
        faculty.setBranch(branch);
        faculty.setDesignation(facultyDTO.getDesignation());

        Faculty savedFaculty = facultyRepository.save(faculty);

        return new FacultyDTO(
                savedFaculty.getId(),
                savedFaculty.getUsername(),
                savedFaculty.getPassword(),
                savedFaculty.getEmail(),
                savedFaculty.getBranch().getCode(),
                savedFaculty.getDesignation()
        );
    }

    public FacultyDTO updateFaculty(Long id, FacultyDTO facultyDTO) {
        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        Branch branch = branchRepository.findByCode(facultyDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        faculty.setUsername(facultyDTO.getUsername());
        faculty.setEmail(facultyDTO.getEmail());
        faculty.setBranch(branch);
        faculty.setDesignation(facultyDTO.getDesignation());
        facultyRepository.save(faculty);

        return new FacultyDTO(
                faculty.getId(),
                faculty.getUsername(),
                null,
                faculty.getEmail(),
                faculty.getBranch().getCode(),
                faculty.getDesignation()
        );
    }


    public ClassScheduleDTO createSchedule(ClassScheduleDTO scheduleDTO) {
        Faculty faculty = facultyRepository.findByUsername(scheduleDTO.getFacultyName())
                .orElseThrow(() -> new RuntimeException("Faculty not found with ID: " + scheduleDTO.getFacultyName()));

        Branch branch = branchRepository.findByCode(scheduleDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + scheduleDTO.getBranchId()));

        ClassSchedule schedule = new ClassSchedule();
        schedule.setFaculty(faculty);
        schedule.setBranch(branch);
        schedule.setBatch(scheduleDTO.getBatch());
        schedule.setSection(scheduleDTO.getSection());
        schedule.setCourseCode(scheduleDTO.getCourseCode());
        schedule.setStartTime(scheduleDTO.getStartTime());
        schedule.setEndTime(scheduleDTO.getEndTime());
        schedule.setLocation(scheduleDTO.getLocation());

        ClassSchedule savedSchedule = classScheduleRepository.save(schedule);

        return new ClassScheduleDTO(
                savedSchedule.getId(),
                faculty.getUsername(), // ✅ Added
                branch.getId(),
                branch.getCode(), // ✅ Added
                savedSchedule.getBatch(),
                savedSchedule.getSection(),
                savedSchedule.getCourseCode(),
                savedSchedule.getStartTime(),
                savedSchedule.getEndTime(),
                savedSchedule.getLocation()
        );
    }

    public List<ClassScheduleDTO> getSchedules() {
        return classScheduleRepository.findAll().stream()
                .map(schedule -> new ClassScheduleDTO(
                        schedule.getId(),
                        schedule.getFaculty().getUsername(), // ✅ Added
                        schedule.getBranch().getId(),
                        schedule.getBranch().getCode(), // ✅ Added
                        schedule.getBatch(),
                        schedule.getSection(),
                        schedule.getCourseCode(),
                        schedule.getStartTime(),
                        schedule.getEndTime(),
                        schedule.getLocation()
                ))
                .collect(Collectors.toList());
    }

    public ClassScheduleDTO updateSchedule(Long id, ClassScheduleDTO scheduleDTO) {
        ClassSchedule schedule = classScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with ID: " + id));

        Faculty faculty = facultyRepository.findByUsername(scheduleDTO.getFacultyName())
                .orElseThrow(() -> new RuntimeException("Faculty not found with ID: " + scheduleDTO.getFacultyName()));

        Branch branch = branchRepository.findByCode(scheduleDTO.getBranchCode())
                .orElseThrow(() -> new RuntimeException("Branch not found with ID: " + scheduleDTO.getBranchId()));

        schedule.setFaculty(faculty);
        schedule.setBranch(branch);
        schedule.setBatch(scheduleDTO.getBatch());
        schedule.setSection(scheduleDTO.getSection());
        schedule.setCourseCode(scheduleDTO.getCourseCode());
        schedule.setStartTime(scheduleDTO.getStartTime());
        schedule.setEndTime(scheduleDTO.getEndTime());
        schedule.setLocation(scheduleDTO.getLocation());

        ClassSchedule updatedSchedule = classScheduleRepository.save(schedule);

        return new ClassScheduleDTO(
                updatedSchedule.getId(),
                faculty.getUsername(), // ✅ Added
                branch.getId(),
                branch.getCode(), // ✅ Added
                updatedSchedule.getBatch(),
                updatedSchedule.getSection(),
                updatedSchedule.getCourseCode(),
                updatedSchedule.getStartTime(),
                updatedSchedule.getEndTime(),
                updatedSchedule.getLocation()
        );
    }

    public void deleteSchedule(Long id) {
        ClassSchedule schedule = classScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with ID: " + id));
        classScheduleRepository.delete(schedule);
    }



    public NoticeDTO createNotice(NoticeDTO noticeDTO) {
        Admin admin = adminRepository.findById(noticeDTO.getPostedById())
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        Notice notice = new Notice();
        notice.setTitle(noticeDTO.getTitle());
        notice.setContent(noticeDTO.getContent());
        notice.setPostedAt(noticeDTO.getPostedAt());
        notice.setPostedBy(admin);

        Notice savedNotice = noticeRepository.save(notice);

        NoticeDTO noticeDto = new NoticeDTO();
        noticeDto.setId(savedNotice.getId());
        noticeDto.setTitle(savedNotice.getTitle());
        noticeDto.setContent(savedNotice.getContent());
        noticeDto.setPostedAt(savedNotice.getPostedAt());
        noticeDto.setPostedById(savedNotice.getPostedBy().getId());

        return noticeDto;
    }

    public List<NoticeDTO> getAllNotices() {
        List<Notice> notices = noticeRepository.findAll();
        return notices.stream()
                .map(notice -> new NoticeDTO(
                        notice.getId(),
                        notice.getTitle(),
                        notice.getContent(),
                        notice.getPostedAt(),
                        notice.getPostedBy() != null ? notice.getPostedBy().getId() : null
                ))
                .collect(Collectors.toList());
    }


    public NoticeDTO getNoticeById(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        return new NoticeDTO(
                notice.getId(),
                notice.getTitle(),
                notice.getContent(),
                notice.getPostedAt(),
                notice.getPostedBy() != null ? notice.getPostedBy().getId() : null
        );
    }

    public NoticeDTO updateNotice(Long id, NoticeDTO updatedNoticeDTO) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        notice.setTitle(updatedNoticeDTO.getTitle());
        notice.setContent(updatedNoticeDTO.getContent());
        notice.setPostedAt(updatedNoticeDTO.getPostedAt());

        if (updatedNoticeDTO.getPostedById() != null) {
            Admin admin = adminRepository.findById(updatedNoticeDTO.getPostedById())
                    .orElseThrow(() -> new RuntimeException("Admin not found"));
            notice.setPostedBy(admin);
        }

        Notice updatedNotice = noticeRepository.save(notice);

        return new NoticeDTO(
                updatedNotice.getId(),
                updatedNotice.getTitle(),
                updatedNotice.getContent(),
                updatedNotice.getPostedAt(),
                updatedNotice.getPostedBy() != null ? updatedNotice.getPostedBy().getId() : null
        );
    }

    public void deleteNotice(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));
        noticeRepository.delete(notice);
    }

    public List<LeaveRequestDTO> getAllLeaves() {
        return leaveRepository.findAll().stream()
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

    public LeaveRequestDTO approveLeave(Long id, LeaveRequestDTO leaveRequest) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        leave.setStatus(leaveRequest.getStatus());
        leaveRepository.save(leave);
        return leaveRequest;
    }

    public BranchDTO createBranch(BranchDTO branchDTO) {
        Branch branch = new Branch();
        branch.setName(branchDTO.getName());
        branch.setCode(branchDTO.getCode());
        branchRepository.save(branch);
        return branchDTO;
    }

    public List<BranchDTO> getAllBranches() {
        return branchRepository.findAll().stream()
                .map(b -> new BranchDTO(b.getId(), b.getName(), b.getCode()))
                .collect(Collectors.toList());
    }
}