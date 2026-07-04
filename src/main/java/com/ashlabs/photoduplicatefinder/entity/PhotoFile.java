package com.ashlabs.photoduplicatefinder.entity;

import com.ashlabs.photoduplicatefinder.enums.PhotoStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhotoFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scan_session_id")
    private ScanSession scanSession;

    private String fileName;

    private String extension;

    @Column(length = 1000)
    private String absolutePath;

    @Column(length = 1000)
    private String parentFolder;

    private Long size;

    private Integer width;

    private Integer height;

    private LocalDateTime createdDate;

    private LocalDateTime modifiedDate;

    @Enumerated(EnumType.STRING)
    private PhotoStatus status;

}
