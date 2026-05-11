package com.example.fileshare.repository;

import com.example.fileshare.model.FileData;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface FileRepository extends MongoRepository<FileData, String> {
    List<FileData> findByUploadedBy(String email);
}
