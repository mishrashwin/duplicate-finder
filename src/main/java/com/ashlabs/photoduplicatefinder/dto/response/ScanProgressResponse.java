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
public class ScanProgressResponse {

    private long foldersVisited;

    private long filesVisited;

    private long imagesFound;

    private long imagesPersisted;

    private long skippedFiles;

    private long errorFiles;

    private String currentFolder;

    private String currentFile;

    private long elapsedTime;

}
