package com.ashlabs.photoduplicatefinder.service.metadata;

import com.ashlabs.photoduplicatefinder.entity.PhotoFile;

import java.io.IOException;
import java.nio.file.Path;

public interface MetadataExtractionService {

    PhotoFile extract(Path path) throws IOException;

}
