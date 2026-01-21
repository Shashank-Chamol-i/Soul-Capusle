package com.backend.SoulApp.repository;

import com.backend.SoulApp.model.ScheduledEmail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ScheduleEmailRepository extends JpaRepository<ScheduledEmail , Long> {
    List<ScheduledEmail> findBySentFalseAndScheduleTimeAfter(LocalDateTime time);

}
