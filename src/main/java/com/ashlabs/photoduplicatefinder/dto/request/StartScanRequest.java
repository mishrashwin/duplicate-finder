package com.ashlabs.photoduplicatefinder.dto.request;

import lombok.Data;

@Data
public class StartScanRequest {

    private String rootPath;

    private Integer batchSize;

    private Integer threadCount;

    private Boolean followLinks;

    private Boolean skipHidden;
}
