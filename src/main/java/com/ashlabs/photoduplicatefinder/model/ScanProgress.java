package com.ashlabs.photoduplicatefinder.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScanProgress {

    private long foldersVisited;

    private long filesVisited;

    private long imagesFound;

    private long imagesPersisted;

    private long skippedFiles;

    private long errorFiles;

    private String currentFolder;

    private String currentFile;

    private long startTime;

}
