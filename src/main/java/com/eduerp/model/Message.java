package com.eduerp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private User receiver;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(name = "is_read")
    private boolean isRead = false;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    // Constructors
    public Message() {}

    // Getters
    public Long getId() { return id; }
    public User getSender() { return sender; }
    public User getReceiver() { return receiver; }
    public String getText() { return text; }
    public boolean isRead() { return isRead; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setSender(User sender) { this.sender = sender; }
    public void setReceiver(User receiver) { this.receiver = receiver; }
    public void setText(String text) { this.text = text; }
    public void setRead(boolean isRead) { this.isRead = isRead; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User sender, receiver;
        private String text;
        private boolean isRead = false;

        public Builder sender(User sender) { this.sender = sender; return this; }
        public Builder receiver(User receiver) { this.receiver = receiver; return this; }
        public Builder text(String text) { this.text = text; return this; }
        public Builder isRead(boolean isRead) { this.isRead = isRead; return this; }

        public Message build() {
            Message m = new Message();
            m.sender = this.sender;
            m.receiver = this.receiver;
            m.text = this.text;
            m.isRead = this.isRead;
            return m;
        }
    }
}
