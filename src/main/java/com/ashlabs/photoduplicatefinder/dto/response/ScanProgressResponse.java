package com.ashlabs.photoduplicatefinder.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScanProgressResponse {

    private Long id;

    private String fileName;

    private String extension;

    private String absolutePath;

    private Long fileSize;

    private LocalDateTime createdDate;

    private LocalDateTime modifiedDate;

    private Integer width;

    private Integer height;

    private String sha256;

    private Boolean duplicate;
}
