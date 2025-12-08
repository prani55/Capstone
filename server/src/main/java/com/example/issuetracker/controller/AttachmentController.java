package com.example.issuetracker.controller;

import com.example.issuetracker.repository.AttachmentRepository;
import com.example.issuetracker.service.impl.FileStorageServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Autowired
    private FileStorageServiceImpl fileStorageService;

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long id) throws Exception {
        var opt = attachmentRepository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        var att = opt.get();
        Resource r = fileStorageService.loadAsResource(att.getFilePath());
        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(att.getFileType() == null ? MediaType.APPLICATION_OCTET_STREAM_VALUE : att.getFileType()))
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + att.getFileName() + "\"")
                .body(r);
    }
}
