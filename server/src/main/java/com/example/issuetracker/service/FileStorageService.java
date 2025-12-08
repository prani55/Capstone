package com.example.issuetracker.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.List;

public interface FileStorageService {
    Path store(Long issueId, MultipartFile file) throws Exception;
    Resource loadAsResource(String path) throws Exception;
    List<Path> storeAll(Long issueId, List<MultipartFile> files) throws Exception;
}
