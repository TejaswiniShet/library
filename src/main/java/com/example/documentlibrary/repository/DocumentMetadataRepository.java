package com.example.documentlibrary.repository;

import com.example.documentlibrary.model.DocumentMetadata;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DocumentMetadataRepository
        extends MongoRepository<DocumentMetadata, String> {
}