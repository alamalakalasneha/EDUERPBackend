package com.eduerp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private String fileUrl;
    private String note;
    private Integer marks;
    private String feedback;
    private boolean graded = false;
    private LocalDateTime submittedAt;

    @PrePersist
    protected void onCreate() { submittedAt = LocalDateTime.now(); }

    public Submission() {}

    public Long getId() { return id; }
    public Assignment getAssignment() { return assignment; }
    public User getStudent() { return student; }
    public String getFileUrl() { return fileUrl; }
    public String getNote() { return note; }
    public Integer getMarks() { return marks; }
    public String getFeedback() { return feedback; }
    public boolean isGraded() { return graded; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }

    public void setId(Long id) { this.id = id; }
    public void setAssignment(Assignment assignment) { this.assignment = assignment; }
    public void setStudent(User student) { this.student = student; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    public void setNote(String note) { this.note = note; }
    public void setMarks(Integer marks) { this.marks = marks; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public void setGraded(boolean graded) { this.graded = graded; }
}
