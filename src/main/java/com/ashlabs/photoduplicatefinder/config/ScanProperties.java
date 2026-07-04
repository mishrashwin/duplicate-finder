package com.ashlabs.photoduplicatefinder.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "scanner")
public class ScanProperties {

    private String rootPath;

    private int batchSize;

    private int threadCount;

    private boolean followLinks;

    private boolean skipHidden;

    private List<String> supportedExtensions;

}