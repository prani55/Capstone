package com.example.issuetracker.service;

import com.example.issuetracker.dto.IssueDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IssueService {
    IssueDTO create(IssueDTO dto);
    IssueDTO update(Long id, IssueDTO dto);
    IssueDTO findById(Long id);
    void delete(Long id);
    Page<IssueDTO> search(String q, String status, String priority, Pageable pageable);
}

