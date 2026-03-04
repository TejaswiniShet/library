package com.example.documentlibrary.service;

import com.example.documentlibrary.model.DocumentMetadata;
import com.example.documentlibrary.repository.DocumentMetadataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    @Autowired
    private S3Service s3Service;

    @Autowired
    private DocumentMetadataRepository repository;

    @Value("${app.s3.bucket}")
    private String bucketName;

    public String uploadDocument(MultipartFile file, List<String> tags) throws IOException {

        String objectKey = UUID.randomUUID() + "_" + file.getOriginalFilename();

        s3Service.uploadFile(file, objectKey);

        DocumentMetadata metadata = new DocumentMetadata();
        metadata.setFileName(file.getOriginalFilename());
        metadata.setFileSize(file.getSize());
        metadata.setMimeType(file.getContentType());
        metadata.setS3Bucket(bucketName);
        metadata.setS3ObjectKey(objectKey);
        metadata.setTags(tags);
        metadata.setUploadTime(LocalDateTime.now());

        DocumentMetadata saved = repository.save(metadata);
        System.out.println("Saving metadata to MongoDB...");
        repository.save(metadata);
        System.out.println("Metadata saved with ID: " + metadata.getId());

        return saved.getId();
    }
}