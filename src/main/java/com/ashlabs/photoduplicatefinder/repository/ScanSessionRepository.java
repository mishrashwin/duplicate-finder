package com.ashlabs.photoduplicatefinder.repository;

import com.ashlabs.photoduplicatefinder.entity.ScanSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanSessionRepository
        extends JpaRepository<ScanSession, Long> {
}
