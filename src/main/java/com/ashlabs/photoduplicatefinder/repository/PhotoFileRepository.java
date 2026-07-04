package com.ashlabs.photoduplicatefinder.repository;

import com.ashlabs.photoduplicatefinder.entity.PhotoFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotoFileRepository extends JpaRepository<PhotoFile, Long> {

}
