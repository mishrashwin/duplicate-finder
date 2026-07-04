package com.ashlabs.photoduplicatefinder.service.scanner;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Getter
@Setter
@Service
public class ScanStatisticsService {

    private AtomicLong totalFiles = new AtomicLong(0);

    private AtomicLong imageFiles = new AtomicLong(0);

    private AtomicLong skippedFiles = new AtomicLong(0);

    public void incrementTotalFiles() {
        totalFiles.incrementAndGet();
    }

    public void incrementImageFiles() {
        imageFiles.incrementAndGet();
    }

    public void incrementSkippedFiles() {
        skippedFiles.incrementAndGet();
    }

    public void reset() {
        totalFiles.set(0);
        imageFiles.set(0);
        skippedFiles.set(0);
    }
}
