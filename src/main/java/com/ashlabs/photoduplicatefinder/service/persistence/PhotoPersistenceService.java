package com.ashlabs.photoduplicatefinder.service.persistence;

import com.ashlabs.photoduplicatefinder.entity.PhotoFile;
import com.ashlabs.photoduplicatefinder.repository.PhotoFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhotoPersistenceService {

    private final PhotoFileRepository photoFileRepository;

    @Transactional
    public PhotoFile save(PhotoFile photoFile) {
        return photoFileRepository.save(photoFile);
    }

    @Transactional
    public List<PhotoFile> saveAll(List<PhotoFile> photoFiles) {
        return photoFileRepository.saveAll(photoFiles);
    }

    public List<PhotoFile> findAll() {
        return photoFileRepository.findAll();
    }

}
