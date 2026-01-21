package com.backend.SoulApp.repository;

import com.backend.SoulApp.model.PublicMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PublicMessageRepository extends JpaRepository<PublicMessage, Long> {

    // For the History view
    List<PublicMessage> findByUserId(Long userId);

    // For the main Capsule view (messages scheduled for the future)
    List<PublicMessage> findByPublishTimeAfter(java.time.LocalDateTime now);

    // For public messages (messages scheduled for the past)
    List<PublicMessage> findByPublishTimeBefore(java.time.LocalDateTime now);

    // For CRUD Delete/Update to enforce ownership check
    Optional<PublicMessage> findByIdAndUserId(Long id, Long userId);
}