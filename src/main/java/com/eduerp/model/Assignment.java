package com.eduerp.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "assignments")
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    private String description;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private String course;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private User faculty;

    private LocalDate dueDate;
    private Integer totalMarks;

    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    public enum Status { ACTIVE, CLOSED }

    public Assignment() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSubject() { return subject; }
    public String getCourse() { return course; }
    public User getFaculty() { return faculty; }
    public LocalDate getDueDate() { return dueDate; }
    public Integer getTotalMarks() { return totalMarks; }
    public Status getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setCourse(String course) { this.course = course; }
    public void setFaculty(User faculty) { this.faculty = faculty; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setTotalMarks(Integer totalMarks) { this.totalMarks = totalMarks; }
    public void setStatus(Status status) { this.status = status; }
}
