package com.backend.SoulApp.controller;

import com.backend.SoulApp.model.PublicMessage;
import com.backend.SoulApp.repository.PublicMessageRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/public-capsule")
@CrossOrigin(origins = "*")
public class PublicMessageController {

    private final PublicMessageRepository repository;


    private final Long DUMMY_USER_ID = 1L;

    public PublicMessageController(PublicMessageRepository repository) {
        this.repository = repository;
    }


    @PostMapping
    public PublicMessage createMessage(@RequestBody PublicMessage message) {
        message.setUserId(DUMMY_USER_ID);
        message.setEmotionAnalysis(null);
        return repository.save(message);
    }

    // READ: Get ALL messages (active/hidden + revealed/public) for the main feed
    @GetMapping("/all")
    public List<PublicMessage> getAllMessages() {
        List<PublicMessage> active = repository.findByPublishTimeAfter(LocalDateTime.now());
        List<PublicMessage> revealed = repository.findByPublishTimeBefore(LocalDateTime.now());

        // Combine, sort by publish time (newest first), and return
        return Stream.concat(active.stream(), revealed.stream())
                .sorted((m1, m2) -> m2.getPublishTime().compareTo(m1.getPublishTime()))
                .collect(Collectors.toList());
    }

    // READ: Get all messages for the current user (History View)
    @GetMapping("/history")
    public List<PublicMessage> getMyHistory() {
        return repository.findByUserId(DUMMY_USER_ID);
    }

    // DELETE: Delete a message by ID, enforcing ownership (ID 1)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        Optional<PublicMessage> message = repository.findByIdAndUserId(id, DUMMY_USER_ID);

        if (message.isPresent()) {
            repository.delete(message.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}