package com.backend.SoulApp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class PublicMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String messageContent;

    private LocalDateTime publishTime;

    // Hardcoded User ID for non-authenticated CRUD
    private Long userId = 1L;

    private String emotionAnalysis;
}