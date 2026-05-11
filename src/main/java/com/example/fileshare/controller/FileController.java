package com.example.fileshare.controller;

import com.example.fileshare.model.FileData;
import com.example.fileshare.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:5173")
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public FileData uploadFile(@RequestParam("file") MultipartFile file,
                               @RequestParam("email") String email) throws IOException {
        return fileService.saveFile(file, email);
    }

    @GetMapping("/user/{email}")
    public List<FileData> getUserFiles(@PathVariable String email) {
        return fileService.getFilesByUser(email);
    }
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String id) {
        FileData file = fileService.getFileById(id);
        if(file == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFileName() + "\"")
                .header(HttpHeaders.CONTENT_TYPE, file.getFileType())
                .body(file.getData());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFile(@PathVariable String id) {
        FileData file = fileService.getFileById(id);
        if (file == null) return ResponseEntity.notFound().build();

        fileService.deleteFileById(id);
        return ResponseEntity.ok("File deleted successfully");
    }

}
