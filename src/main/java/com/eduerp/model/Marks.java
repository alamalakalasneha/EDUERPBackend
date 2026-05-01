package com.eduerp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "marks")
public class Marks {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private User faculty;

    private String subject;
    private Integer semester;
    private Integer marks;
    private Integer totalMarks;

    @Enumerated(EnumType.STRING)
    private ExamType examType;

    public enum ExamType { MID, END, ASSIGNMENT, QUIZ }

    public Marks() {}

    public Long getId() { return id; }
    public User getStudent() { return student; }
    public User getFaculty() { return faculty; }
    public String getSubject() { return subject; }
    public Integer getSemester() { return semester; }
    public Integer getMarks() { return marks; }
    public Integer getTotalMarks() { return totalMarks; }
    public ExamType getExamType() { return examType; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(User student) { this.student = student; }
    public void setFaculty(User faculty) { this.faculty = faculty; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public void setMarks(Integer marks) { this.marks = marks; }
    public void setTotalMarks(Integer totalMarks) { this.totalMarks = totalMarks; }
    public void setExamType(ExamType examType) { this.examType = examType; }
}
