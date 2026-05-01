package com.eduerp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true, nullable = false)
    private String studentId;

    private String department;
    private Integer semester;
    private Integer year;
    private Double cgpa;
    private String address;
    private String guardianName;
    private String guardianPhone;

    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    public enum Status { ACTIVE, SUSPENDED, GRADUATED }

    public Student() {}

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getStudentId() { return studentId; }
    public String getDepartment() { return department; }
    public Integer getSemester() { return semester; }
    public Integer getYear() { return year; }
    public Double getCgpa() { return cgpa; }
    public String getAddress() { return address; }
    public String getGuardianName() { return guardianName; }
    public String getGuardianPhone() { return guardianPhone; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setDepartment(String department) { this.department = department; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public void setYear(Integer year) { this.year = year; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
    public void setAddress(String address) { this.address = address; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }
    public void setGuardianPhone(String guardianPhone) { this.guardianPhone = guardianPhone; }
    public void setStatus(Status status) { this.status = status; }
}
