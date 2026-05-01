package com.eduerp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "fees")
public class Fees {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private Double amount;
    private Integer semester;
    private LocalDate dueDate;
    private LocalDate paidDate;
    private String paymentMethod;
    private String transactionId;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    public enum Status { PAID, PENDING, OVERDUE }

    public Fees() {}

    public Long getId() { return id; }
    public User getStudent() { return student; }
    public Double getAmount() { return amount; }
    public Integer getSemester() { return semester; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getPaidDate() { return paidDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getTransactionId() { return transactionId; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(User student) { this.student = student; }
    public void setAmount(Double amount) { this.amount = amount; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setPaidDate(LocalDate paidDate) { this.paidDate = paidDate; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public void setStatus(Status status) { this.status = status; }
}
