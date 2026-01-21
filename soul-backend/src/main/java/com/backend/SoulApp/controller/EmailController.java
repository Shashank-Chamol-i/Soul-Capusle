package com.backend.SoulApp.controller;

import com.backend.SoulApp.model.ScheduledEmail;
import com.backend.SoulApp.repository.ScheduleEmailRepository;
import com.backend.SoulApp.service.PreciseEmailScheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/email")
public class EmailController {
    @Autowired
    private ScheduleEmailRepository scheduleEmailRepository;

    @Autowired
    private PreciseEmailScheduler preciseEmailScheduler;

    @PostMapping("/schedule")
    public String scheduleEmail(@RequestBody ScheduledEmail email){
        email.setSent(false);
        scheduleEmailRepository.save(email);
        preciseEmailScheduler.scheduleEmail(email);
        return "Email scheduled successfully for " + email.getScheduleTime();
    }
}
