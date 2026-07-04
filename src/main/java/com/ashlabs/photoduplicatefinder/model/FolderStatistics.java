package com.ashlabs.photoduplicatefinder.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FolderStatistics {

    private String folderPath;

    private Long totalFiles;

    private Long duplicateFiles;

    private Long totalSize;

    private Long duplicateSize;
}
