package com.example.issuetracker.dto;

public class AttachmentDTO {
    private Long id;
    private String filename;
    private String contentType;
    private Long size;

    public AttachmentDTO() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }
    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
    public Long getSize() { return size; }
    public void setSize(Long size) { this.size = size; }
}
