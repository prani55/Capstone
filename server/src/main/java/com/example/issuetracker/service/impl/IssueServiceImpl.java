package com.example.issuetracker.service.impl;

import com.example.issuetracker.dto.AttachmentDTO;
import com.example.issuetracker.dto.IssueDTO;
import com.example.issuetracker.entity.Attachment;
import com.example.issuetracker.entity.Issue;
import com.example.issuetracker.entity.IssuePriority;
import com.example.issuetracker.entity.IssueStatus;
import com.example.issuetracker.repository.AttachmentRepository;
import com.example.issuetracker.repository.IssueRepository;
import com.example.issuetracker.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Override
    public IssueDTO create(IssueDTO dto) {
        Issue issue = new Issue();
        issue.setTitle(dto.getTitle());
        issue.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            try { issue.setStatus(IssueStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getPriority() != null) {
            try { issue.setPriority(IssuePriority.valueOf(dto.getPriority())); } catch (Exception ignored) {}
        }
        Issue saved = issueRepository.save(issue);
        return toDto(saved);
    }

    @Override
    public IssueDTO update(Long id, IssueDTO dto) {
        Issue issue = issueRepository.findById(id).orElseThrow(() -> new RuntimeException("Issue not found"));
        issue.setTitle(dto.getTitle());
        issue.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            try { issue.setStatus(IssueStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getPriority() != null) {
            try { issue.setPriority(IssuePriority.valueOf(dto.getPriority())); } catch (Exception ignored) {}
        }
        Issue saved = issueRepository.save(issue);
        return toDto(saved);
    }

    @Override
    public IssueDTO findById(Long id) {
        Issue issue = issueRepository.findById(id).orElseThrow(() -> new RuntimeException("Issue not found"));
        return toDto(issue);
    }

    @Override
    public void delete(Long id) {
        issueRepository.deleteById(id);
    }

    @Override
    public Page<IssueDTO> search(String q, String status, String priority, Pageable pageable) {
        return issueRepository.search(q, status, priority, pageable).map(this::toDto);
    }

    private IssueDTO toDto(Issue issue) {
        return com.example.issuetracker.util.IssueMapper.toDto(issue);
    }
}
