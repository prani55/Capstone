package com.example.issuetracker.controller;

import com.example.issuetracker.dto.IssueDTO;
import com.example.issuetracker.service.FileStorageService;
import com.example.issuetracker.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @Autowired
    private FileStorageService fileStorageService;
    @Autowired
    private com.example.issuetracker.repository.AttachmentRepository attachmentRepository;

    @PostMapping
    public IssueDTO create(@jakarta.validation.Valid @RequestBody com.example.issuetracker.dto.IssueRequest req) {
        com.example.issuetracker.dto.IssueDTO dto = new com.example.issuetracker.dto.IssueDTO();
        dto.setTitle(req.getTitle());
        dto.setDescription(req.getDescription());
        dto.setStatus(req.getStatus());
        dto.setPriority(req.getPriority());
        return issueService.create(dto);
    }

    @GetMapping("/{id}")
    public IssueDTO get(@PathVariable Long id) {
        return issueService.findById(id);
    }

    @PutMapping("/{id}")
    public IssueDTO update(@PathVariable Long id, @jakarta.validation.Valid @RequestBody com.example.issuetracker.dto.IssueRequest req) {
        com.example.issuetracker.dto.IssueDTO dto = new com.example.issuetracker.dto.IssueDTO();
        dto.setTitle(req.getTitle());
        dto.setDescription(req.getDescription());
        dto.setStatus(req.getStatus());
        dto.setPriority(req.getPriority());
        return issueService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        issueService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public Page<IssueDTO> list(@RequestParam(required = false) String q,
                               @RequestParam(required = false) String status,
                               @RequestParam(required = false) String priority,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return issueService.search(q, status, priority, pageable);
    }

    @PostMapping(path = "/{id}/attachments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadAttachments(@PathVariable Long id, @RequestParam("files") List<MultipartFile> files) throws Exception {
        fileStorageService.storeAll(id, files);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/attachments")
    public List<com.example.issuetracker.dto.AttachmentDTO> listAttachments(@PathVariable Long id) {
        var atts = attachmentRepository.findByIssueId(id);
        return atts.stream().map(a -> {
            com.example.issuetracker.dto.AttachmentDTO dto = new com.example.issuetracker.dto.AttachmentDTO();
            dto.setId(a.getId());
            dto.setFilename(a.getFileName());
            dto.setContentType(a.getFileType());
            try {
                long size = Files.size(Paths.get(a.getFilePath()));
                dto.setSize(size);
            } catch (Exception e) {
                dto.setSize(null);
            }
            return dto;
        }).collect(Collectors.toList());
    }
}

