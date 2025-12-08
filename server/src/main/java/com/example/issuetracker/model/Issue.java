package com.example.issuetracker.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

// Deprecated model placeholder (no JPA annotations)
public class Issue {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
    private List<Attachment> attachments = new ArrayList<>();

    public Issue() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
    public List<Attachment> getAttachments() { return attachments; }
    public void setAttachments(List<Attachment> attachments) { this.attachments = attachments; }
}
