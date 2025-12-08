package com.example.issuetracker.service.impl;

import com.example.issuetracker.entity.Attachment;
import com.example.issuetracker.entity.Issue;
import com.example.issuetracker.repository.AttachmentRepository;
import com.example.issuetracker.repository.IssueRepository;
import com.example.issuetracker.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final Path rootLocation;

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Autowired
    private IssueRepository issueRepository;

    public FileStorageServiceImpl(@Value("${file.upload-dir:uploads}") String uploadDir) throws Exception {
        this.rootLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(this.rootLocation);
    }

    @Override
    public Path store(Long issueId, MultipartFile file) throws Exception {
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        String uid = UUID.randomUUID().toString();
        String filename = uid + "-" + original;
        Path issueDir = this.rootLocation.resolve(String.valueOf(issueId));
        Files.createDirectories(issueDir);
        Path target = issueDir.resolve(filename);
        Files.copy(file.getInputStream(), target);

        // persist metadata
        Issue issue = issueRepository.findById(issueId).orElse(null);
        Attachment a = new Attachment();
        a.setFileName(original);
        a.setFileType(file.getContentType());
        a.setFilePath(target.toString());
        if (issue != null) a.setIssue(issue);
        attachmentRepository.save(a);

        return target;
    }

    @Override
    public List<Path> storeAll(Long issueId, List<MultipartFile> files) throws Exception {
        List<Path> out = new ArrayList<>();
        for (MultipartFile f : files) {
            out.add(store(issueId, f));
        }
        return out;
    }

    @Override
    public Resource loadAsResource(String path) throws Exception {
        try {
            Path p = Paths.get(path).toAbsolutePath().normalize();
            Resource resource = new UrlResource(p.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read file: " + path);
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Could not read file: " + path, e);
        }
    }
}
