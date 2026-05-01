package com.eduerp.controller;

import com.eduerp.model.*;
import com.eduerp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

// ─── Faculty Controller ───────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
class FacultyController {
    private final FacultyRepository facultyRepository;

    @GetMapping
    public List<Faculty> getAll() { return facultyRepository.findAll(); }

    @GetMapping("/me")
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<?> getMe(@AuthenticationPrincipal User user) {
        return facultyRepository.findByUserId(user.getId())
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<?> updateMe(@AuthenticationPrincipal User user,
                                      @RequestBody Faculty updated) {
        return facultyRepository.findByUserId(user.getId()).map(f -> {
            f.setBio(updated.getBio());
            f.setSpecialization(updated.getSpecialization());
            return ResponseEntity.ok(facultyRepository.save(f));
        }).orElse(ResponseEntity.notFound().build());
    }
}

// ─── Assignment Controller ────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
class AssignmentController {
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;

    @GetMapping
    public List<Assignment> getAll(@AuthenticationPrincipal User user) {
        if (user.getRole() == User.Role.FACULTY)
            return assignmentRepository.findByFacultyId(user.getId());
        return assignmentRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<?> create(@AuthenticationPrincipal User user,
                                    @RequestBody Assignment assignment) {
        assignment.setFaculty(user);
        return ResponseEntity.ok(assignmentRepository.save(assignment));
    }

    @PostMapping("/{id}/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> submit(@PathVariable Long id,
                                    @AuthenticationPrincipal User user,
                                    @RequestBody Submission submission) {
        if (submissionRepository.findByAssignmentIdAndStudentId(id, user.getId()).isPresent())
            return ResponseEntity.badRequest().body(Map.of("message", "Already submitted"));

        return assignmentRepository.findById(id).map(a -> {
            submission.setAssignment(a);
            submission.setStudent(user);
            return ResponseEntity.ok(submissionRepository.save(submission));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/grade/{studentId}")
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<?> grade(@PathVariable Long id, @PathVariable Long studentId,
                                   @RequestBody Map<String, Object> body) {
        return submissionRepository.findByAssignmentIdAndStudentId(id, studentId).map(s -> {
            s.setMarks((Integer) body.get("marks"));
            s.setFeedback((String) body.get("feedback"));
            s.setGraded(true);
            return ResponseEntity.ok(submissionRepository.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('FACULTY','ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        assignmentRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted"));
    }
}

// ─── Message Controller ───────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
class MessageController {
    private final MessageRepository messageRepository;

    @GetMapping("/{userId}")
    public List<Message> getConversation(@AuthenticationPrincipal User user,
                                         @PathVariable Long userId) {
        return messageRepository.findConversation(user.getId(), userId);
    }

    @PostMapping
    public ResponseEntity<?> send(@AuthenticationPrincipal User user,
                                  @RequestBody Map<String, Object> body) {
        Message msg = Message.builder()
                .sender(user)
                .receiver(User.builder().id(Long.valueOf(body.get("receiverId").toString())).build())
                .text(body.get("text").toString())
                .build();
        return ResponseEntity.ok(messageRepository.save(msg));
    }
}

// ─── Notice Controller ────────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/notices")
@RequiredArgsConstructor
class NoticeController {
    private final NoticeRepository noticeRepository;

    @GetMapping
    public List<Notice> getAll(@AuthenticationPrincipal User user) {
        return noticeRepository.findByTargetRoleInOrderByCreatedAtDesc(
                List.of("all", user.getRole().name().toLowerCase()));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('FACULTY','ADMIN')")
    public ResponseEntity<?> create(@AuthenticationPrincipal User user,
                                    @RequestBody Notice notice) {
        notice.setAuthor(user);
        return ResponseEntity.ok(noticeRepository.save(notice));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('FACULTY','ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        noticeRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted"));
    }
}

// ─── Attendance Controller ────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
class AttendanceController {
    private final AttendanceRepository attendanceRepository;

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<Attendance> getMyAttendance(@AuthenticationPrincipal User user) {
        return attendanceRepository.findByStudentId(user.getId());
    }

    @PostMapping
    @PreAuthorize("hasRole('FACULTY')")
    public ResponseEntity<?> markAttendance(@AuthenticationPrincipal User user,
                                            @RequestBody List<Attendance> records) {
        records.forEach(r -> r.setFaculty(user));
        return ResponseEntity.ok(attendanceRepository.saveAll(records));
    }
}

// ─── Marks Controller ─────────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/marks")
@RequiredArgsConstructor
class MarksController {
    private final MarksRepository marksRepository;

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<Marks> getMyMarks(@AuthenticationPrincipal User user) {
        return marksRepository.findByStudentId(user.getId());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('FACULTY','ADMIN')")
    public ResponseEntity<?> addMarks(@AuthenticationPrincipal User user,
                                      @RequestBody Marks marks) {
        marks.setFaculty(user);
        return ResponseEntity.ok(marksRepository.save(marks));
    }
}

// ─── Fees Controller ──────────────────────────────────────────────────────────
@RestController
@RequestMapping("/api/fees")
@RequiredArgsConstructor
class FeesController {
    private final FeesRepository feesRepository;

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<Fees> getMyFees(@AuthenticationPrincipal User user) {
        return feesRepository.findByStudentId(user.getId());
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Fees> getAllFees() { return feesRepository.findAll(); }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createFee(@RequestBody Fees fees) {
        return ResponseEntity.ok(feesRepository.save(fees));
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<?> payFee(@PathVariable Long id,
                                    @RequestBody Map<String, String> body) {
        return feesRepository.findById(id).map(fee -> {
            fee.setStatus(Fees.Status.PAID);
            fee.setPaidDate(LocalDate.now());
            fee.setPaymentMethod(body.get("paymentMethod"));
            return ResponseEntity.ok(feesRepository.save(fee));
        }).orElse(ResponseEntity.notFound().build());
    }
}
