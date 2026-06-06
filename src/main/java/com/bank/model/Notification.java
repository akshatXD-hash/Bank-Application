package com.bank.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    private String notificationId;
    private String message;
    private Date sentOn;
    private boolean isRead;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public String getNotificationId() { return notificationId; }
    public void setNotificationId(String notificationId) { this.notificationId = notificationId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Date getSentOn() { return sentOn; }
    public void setSentOn(Date sentOn) { this.sentOn = sentOn; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public void send() {}
}
