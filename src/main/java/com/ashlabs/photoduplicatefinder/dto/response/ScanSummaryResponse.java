package com.ashlabs.photoduplicatefinder.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanSummaryResponse {

    private String scanId;

    private String status;

    private Long totalFiles;

    private Long imageFiles;

    private Long skippedFiles;

    private String message;
}
