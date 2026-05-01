package com.eduerp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "faculty")
public class Faculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true, nullable = false)
    private String facultyId;

    private String department;
    private String designation;
    private String qualification;
    private Integer experience;
    private String specialization;
    private String bio;

    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    public enum Status { ACTIVE, ON_LEAVE, INACTIVE }

    public Faculty() {}

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getFacultyId() { return facultyId; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getQualification() { return qualification; }
    public Integer getExperience() { return experience; }
    public String getSpecialization() { return specialization; }
    public String getBio() { return bio; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setFacultyId(String facultyId) { this.facultyId = facultyId; }
    public void setDepartment(String department) { this.department = department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public void setExperience(Integer experience) { this.experience = experience; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setBio(String bio) { this.bio = bio; }
    public void setStatus(Status status) { this.status = status; }
}
