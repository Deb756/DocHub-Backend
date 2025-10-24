package com.org.TodoApp.controller;


import com.org.TodoApp.entity.FileDocument;
import com.org.TodoApp.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin("*")
public class FileController {

    @Autowired
    private FileService fileService;

    // Upload file (Image or PDF)
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        FileDocument savedFile = fileService.uploadFile(file);
        return ResponseEntity.ok("File uploaded successfully! File ID: " + savedFile.getId());
    }

    // Get all files (list on dashboard)
    @GetMapping
    public List<FileDocument> getAllFiles() {
        return fileService.getAllFiles();
    }

    // Download file by ID
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String id) {
        FileDocument fileDoc = fileService.getFileById(id);
        if (fileDoc == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(fileDoc.getType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileDoc.getName() + "\"")
                .body(fileDoc.getFileData());
    }
}
