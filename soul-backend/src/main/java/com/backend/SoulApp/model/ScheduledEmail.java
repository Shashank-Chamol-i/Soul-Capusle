package com.backend.SoulApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class ScheduledEmail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromEmail;
    private String toEmail;
    private String subject;
    private String body;
    private LocalDateTime scheduleTime;
    private boolean sent = false;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getFromEmail() {return fromEmail;}
    public void setFromEmail(String fromEmail) {this.fromEmail = fromEmail;}
    public String getToEmail() {return toEmail;}
    public void setToEmail(String toEmail) {this.toEmail = toEmail;}
    public String getSubject() {return subject;}
    public void setSubject(String subject) {this.subject = subject;}
    public String getBody() {return body;}
    public void setBody(String body) {this.body = body;}
    public LocalDateTime getScheduleTime() {return scheduleTime;}
    public void setScheduleTime(LocalDateTime scheduleTime) {this.scheduleTime = scheduleTime;}
    public boolean isSent() {return sent;}
    public void setSent(boolean sent) {this.sent = sent;}
}
