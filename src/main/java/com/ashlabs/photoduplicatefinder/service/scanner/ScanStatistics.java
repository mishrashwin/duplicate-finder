package com.ashlabs.photoduplicatefinder.service.scanner;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScanStatistics {

  private long totalFiles;

  private long imageFiles;

  private long skippedFiles;

}
