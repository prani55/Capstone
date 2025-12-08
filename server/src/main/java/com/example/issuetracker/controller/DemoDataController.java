package com.example.issuetracker.controller;

import com.example.issuetracker.dto.IssueRequest;
import com.example.issuetracker.service.IssueService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/demo")
@Profile("h2")
public class DemoDataController {

    private final IssueService issueService;

    public DemoDataController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping("/seed")
    public ResponseEntity<?> seed() {
        String[][] samples = new String[][]{
            {"Login fails for existing users","Users report login failures after upgrade","OPEN","HIGH"},
            {"UI: Misaligned button on mobile","Buttons overflow on narrow screens","OPEN","MEDIUM"},
            {"Export CSV contains blank rows","CSV export includes empty rows at end","OPEN","LOW"},
            {"Attachment download times out","Large attachments fail to download","IN_PROGRESS","HIGH"},
            {"Search is slow","Search queries take too long for datasets","OPEN","MEDIUM"},
            {"Notifications missing","Users don't receive notifications for comments","CLOSED","LOW"},
            {"Add pagination to attachments","Attachments list should be paginated","OPEN","LOW"},
            {"Improve accessibility","Add skip link and focus outlines","OPEN","LOW"}
        };

        for (String[] s : samples) {
            com.example.issuetracker.dto.IssueDTO dto = new com.example.issuetracker.dto.IssueDTO();
            dto.setTitle(s[0]);
            dto.setDescription(s[1] + " (seeded at " + LocalDateTime.now() + ")");
            dto.setStatus(s[2]);
            dto.setPriority(s[3]);
            try {
                issueService.create(dto);
            } catch (Exception e) {
                // ignore and continue
            }
        }

        return ResponseEntity.ok("Seed completed");
    }
}
