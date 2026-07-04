package com.ashlabs.photoduplicatefinder.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanSummaryResponse {

    private Long scanSessionId;

    private long totalFiles;

    private long imageFiles;

    private long skippedFiles;

    private long errorFiles;

    private long elapsedTime;

}
