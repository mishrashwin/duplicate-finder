package com.ashlabs.photoduplicatefinder.service.metadata;

import com.ashlabs.photoduplicatefinder.entity.PhotoFile;
import com.ashlabs.photoduplicatefinder.enums.PhotoStatus;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.ZoneId;

@Service
public class MetadataExtractionServiceImpl implements MetadataExtractionService {

    @Override
    public PhotoFile extract(Path path) throws IOException {

        BasicFileAttributes attributes =
                Files.readAttributes(path, BasicFileAttributes.class);

        BufferedImage image = ImageIO.read(path.toFile());

        Integer width = null;
        Integer height = null;

        if (image != null) {
            width = image.getWidth();
            height = image.getHeight();
        }

        return PhotoFile.builder()
                .fileName(path.getFileName().toString())
                .extension(getExtension(path))
                .absolutePath(path.toAbsolutePath().toString())
                .parentFolder(path.getParent().toString())
                .size(attributes.size())
                .createdDate(attributes.creationTime()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime())
                .modifiedDate(attributes.lastModifiedTime()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime())
                .width(width)
                .height(height)
                .status(PhotoStatus.METADATA_EXTRACTED)
                .build();

    }

    private String getExtension(Path path) {

        String filename = path.getFileName().toString();

        int index = filename.lastIndexOf('.');

        if (index == -1) {
            return "";
        }

        return filename.substring(index + 1).toLowerCase();
    }
}
