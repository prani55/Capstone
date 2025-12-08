package com.example.issuetracker.service;

import com.example.issuetracker.entity.*;
import com.example.issuetracker.repository.*;
import com.example.issuetracker.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AttachmentService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final IssueRepository issueRepo;
    private final AttachmentRepository attRepo;

    public Attachment save(Long issueId, MultipartFile file) throws IOException {
        Issue issue = issueRepo.findById(issueId).orElseThrow(() -> new NotFoundException("Issue not found: " + issueId));
        Path dir = Paths.get(uploadDir, issueId.toString());
        Files.createDirectories(dir);

        String stored = UUID.randomUUID().toString() + "-" + Path.of(file.getOriginalFilename()).getFileName();
        Path target = dir.resolve(stored);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        Attachment att = new Attachment();
        att.setIssue(issue);
        att.setFileName(file.getOriginalFilename());
        att.setFileType(file.getContentType());
        att.setFilePath(target.toString());
        return attRepo.save(att);
    }

    public List<Attachment> listByIssue(Long issueId) {
        return attRepo.findByIssueId(issueId);
    }

    public Path loadPath(Attachment a) {
        return Paths.get(a.getFilePath());
    }
}
