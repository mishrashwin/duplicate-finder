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
public class PhotoFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String extension;

    private String absolutePath;

    private Long fileSize;

    private LocalDateTime createdDate;

    private LocalDateTime modifiedDate;

    private Integer width;

    private Integer height;

    private String sha256;

    private Boolean duplicate;
}
