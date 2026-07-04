package com.ashlabs.photoduplicatefinder.entity;

import com.ashlabs.photoduplicatefinder.enums.ScanStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "scan_session")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScanStatus status;

    @Column(nullable = false)
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Long elapsedTimeMillis;

    @Builder.Default
    private Long totalFiles = 0L;

    @Builder.Default
    private Long imageFiles = 0L;

    @Builder.Default
    private Long processedFiles = 0L;

    @Builder.Default
    private Long skippedFiles = 0L;

    @Builder.Default
    private Long errorFiles = 0L;

}