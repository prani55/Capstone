package com.example.issuetracker.util;

import com.example.issuetracker.dto.AttachmentDTO;
import com.example.issuetracker.dto.IssueDTO;
import com.example.issuetracker.entity.Attachment;
import com.example.issuetracker.entity.Issue;

import java.util.stream.Collectors;

public class IssueMapper {
    public static IssueDTO toDto(Issue issue) {
        if (issue == null) return null;
        IssueDTO dto = new IssueDTO();
        dto.setId(issue.getId());
        dto.setTitle(issue.getTitle());
        dto.setDescription(issue.getDescription());
        dto.setStatus(issue.getStatus() != null ? issue.getStatus().name() : null);
        dto.setPriority(issue.getPriority() != null ? issue.getPriority().name() : null);
        dto.setCreatedAt(issue.getCreatedAt());
        dto.setUpdatedAt(issue.getUpdatedAt());
        dto.setAttachments(issue.getAttachments().stream().map(IssueMapper::toAttachmentDto).collect(Collectors.toList()));
        return dto;
    }

    public static AttachmentDTO toAttachmentDto(Attachment a) {
        if (a == null) return null;
        AttachmentDTO ad = new AttachmentDTO();
        ad.setId(a.getId());
        ad.setFilename(a.getFileName());
        ad.setContentType(a.getFileType());
        ad.setSize(null);
        return ad;
    }
}
