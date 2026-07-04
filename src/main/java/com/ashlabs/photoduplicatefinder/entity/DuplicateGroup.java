package com.ashlabs.photoduplicatefinder.entity;

import com.ashlabs.photoduplicatefinder.enums.DuplicateType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DuplicateGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String groupId;

    private String hash;

    @Enumerated(EnumType.STRING)
    private DuplicateType duplicateType;

    private Long fileSize;

    private Integer groupSize;

    private LocalDateTime detectedAt;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "duplicateGroup")
    @Builder.Default
    private Set<DuplicateItem> items = new HashSet<>();
}
