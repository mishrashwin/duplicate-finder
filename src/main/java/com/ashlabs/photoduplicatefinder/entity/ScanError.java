package com.ashlabs.photoduplicatefinder.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "scan_error")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanError {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scan_session_id")
    private ScanSession scanSession;

    @Column(length = 1000)
    private String filePath;

    private String errorType;

    @Column(length = 2000)
    private String message;

    private LocalDateTime occurredAt;

}