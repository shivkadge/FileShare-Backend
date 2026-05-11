package com.example.fileshare.service;

import com.example.fileshare.model.FileData;
import com.example.fileshare.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
public class FileService {

    @Autowired
    private FileRepository fileRepository;

    public FileData saveFile(MultipartFile file, String uploadedBy) throws IOException {
        FileData fileData = new FileData();
        fileData.setFileName(file.getOriginalFilename());
        fileData.setFileType(file.getContentType());
        fileData.setData(file.getBytes());
        fileData.setUploadedBy(uploadedBy);
        return fileRepository.save(fileData);
    }

    public List<FileData> getFilesByUser(String email) {
        return fileRepository.findByUploadedBy(email);
    }

    public FileData getFileById(String id) {
        return fileRepository.findById(id).orElse(null);
    }

    public void deleteFileById(String id) {
        fileRepository.deleteById(id);
    }
}
