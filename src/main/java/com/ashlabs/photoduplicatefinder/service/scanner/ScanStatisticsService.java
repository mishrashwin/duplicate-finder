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
        progress.setStartTime(System.currentTimeMillis());
    }

    public ScanProgress getProgress() {
        return progress;
    }

}
