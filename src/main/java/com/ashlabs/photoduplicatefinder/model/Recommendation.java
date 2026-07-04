package com.ashlabs.photoduplicatefinder.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Recommendation {

    private String type;

    private String message;

    private Long potentialSpaceSaved;

    private Integer filesAffected;
}
