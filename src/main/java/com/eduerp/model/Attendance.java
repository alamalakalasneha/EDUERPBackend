package com.eduerp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private User faculty;

    private String course;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status { PRESENT, ABSENT }

    public Attendance() {}

    public Long getId() { return id; }
    public User getStudent() { return student; }
    public User getFaculty() { return faculty; }
    public String getCourse() { return course; }
    public LocalDate getDate() { return date; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(User student) { this.student = student; }
    public void setFaculty(User faculty) { this.faculty = faculty; }
    public void setCourse(String course) { this.course = course; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setStatus(Status status) { this.status = status; }
}
