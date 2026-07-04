package com.ashlabs.photoduplicatefinder.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "scanner")
public class ScanProperties {

    private List<String> extensions;

}
