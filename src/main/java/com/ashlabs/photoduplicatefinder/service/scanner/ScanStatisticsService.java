package com.ashlabs.photoduplicatefinder.service.scanner;

import com.ashlabs.photoduplicatefinder.model.ScanProgress;
import org.springframework.stereotype.Service;

@Service
public class ScanStatisticsService {

    private final ScanProgress progress = new ScanProgress();

    public void reset() {
        progress.setFoldersVisited(0);
        progress.setFilesVisited(0);
        progress.setImagesFound(0);
        progress.setImagesPersisted(0);
        progress.setSkippedFiles(0);
        progress.setErrorFiles(0);
        progress.setCurrentFolder(null);
        progress.setCurrentFile(null);
        progress.setStartTime(System.currentTimeMillis());
    }

    public ScanProgress getProgress() {
        return progress;
    }

    public void incrementFoldersVisited() {
        progress.setFoldersVisited(progress.getFoldersVisited() + 1);
    }

    public void incrementFilesVisited() {
        progress.setFilesVisited(progress.getFilesVisited() + 1);
    }

    public void incrementImagesFound() {
        progress.setImagesFound(progress.getImagesFound() + 1);
    }

    public void incrementImagesPersisted() {
        progress.setImagesPersisted(progress.getImagesPersisted() + 1);
    }

    public void incrementSkippedFiles() {
        progress.setSkippedFiles(progress.getSkippedFiles() + 1);
    }

    public void incrementErrorFiles() {
        progress.setErrorFiles(progress.getErrorFiles() + 1);
    }

    public void setCurrentFolder(String folder) {
        progress.setCurrentFolder(folder);
    }

    public void setCurrentFile(String file) {
        progress.setCurrentFile(file);
    }

}
