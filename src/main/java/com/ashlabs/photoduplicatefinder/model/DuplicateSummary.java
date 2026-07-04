package com.ashlabs.photoduplicatefinder.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DuplicateSummary {

    private Long totalDuplicates;

    private Long totalSpaceWasted;

    private Long largestDuplicateGroup;

    private List<String> mostAffectedFolders;
}
