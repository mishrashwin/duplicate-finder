package com.ashlabs.photoduplicatefinder.repository;

import com.ashlabs.photoduplicatefinder.entity.ScanError;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanErrorRepository
        extends JpaRepository<ScanError, Long> {
}
