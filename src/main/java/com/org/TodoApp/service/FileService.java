package com.org.TodoApp.service;


import com.org.TodoApp.entity.FileDocument;
import com.org.TodoApp.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class FileService {

    @Autowired
    private FileRepository fileRepository;

    public FileDocument uploadFile(MultipartFile file) throws IOException {
        FileDocument document = new FileDocument(
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize(),
                file.getBytes()
        );
        return fileRepository.save(document);
    }

    public FileDocument getFileById(String id) {
        Optional<FileDocument> fileOpt = fileRepository.findById(id);
        return fileOpt.orElse(null);
    }

    public List<FileDocument> getAllFiles() {
        return fileRepository.findAll();
    }
}
