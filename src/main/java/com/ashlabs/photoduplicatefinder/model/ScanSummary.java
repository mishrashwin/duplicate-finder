package com.ashlabs.photoduplicatefinder.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanSummary {

    private String scanId;

    private String rootPath;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Long durationSeconds;

    private Long totalFiles;

    private Long imageFiles;

    private Long skippedFiles;

    private Long duplicateFiles;

    private Long totalSize;

    private Long duplicateSize;
}
