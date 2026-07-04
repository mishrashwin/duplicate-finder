package com.ashlabs.photoduplicatefinder.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuplicateItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long photoFileId;

    private String filePath;

    private Boolean isOriginal;

    private LocalDateTime addedAt;

    @ManyToOne
    @JoinColumn(name = "duplicate_group_id")
    private DuplicateGroup duplicateGroup;
}
