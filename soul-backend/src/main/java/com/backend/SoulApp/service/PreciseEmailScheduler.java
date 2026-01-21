package com.backend.SoulApp.service;


import com.backend.SoulApp.model.ScheduledEmail;
import com.backend.SoulApp.repository.ScheduleEmailRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class PreciseEmailScheduler {
    private  final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(5);

    private final EmailService emailService;
    private final ScheduleEmailRepository scheduleEmailRepository;

    public PreciseEmailScheduler(EmailService emailService , ScheduleEmailRepository scheduleEmailRepository){
        this.emailService = emailService;
        this.scheduleEmailRepository = scheduleEmailRepository;
    }

    public void scheduleEmail(ScheduledEmail email){
        if (email.getScheduleTime() == null) {
            throw new IllegalArgumentException("Scheduled time cannot be null.");
        }
        long delay = Duration.between(LocalDateTime.now(),email.getScheduleTime()).toMillis();
        if(delay < 0 ) delay = 0;

        scheduler.schedule(()->{
            emailService.sendEmail(email);
            email.setSent(true);
            scheduleEmailRepository.save(email);
        },delay, TimeUnit.MILLISECONDS);
    }
    @PostConstruct
    public void loadPendingEmails(){
        List<ScheduledEmail> pendingEmails = scheduleEmailRepository.findBySentFalseAndScheduleTimeAfter(LocalDateTime.now());
        pendingEmails.forEach(this::scheduleEmail);
    }
}
