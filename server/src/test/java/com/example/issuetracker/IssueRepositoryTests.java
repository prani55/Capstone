package com.example.issuetracker;

import com.example.issuetracker.entity.Issue;
import com.example.issuetracker.entity.IssuePriority;
import com.example.issuetracker.entity.IssueStatus;
import com.example.issuetracker.repository.IssueRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("h2")
public class IssueRepositoryTests {

    @Autowired
    private IssueRepository issueRepository;

    @Test
    public void contextLoadsAndSaveIssue() {
        Issue issue = new Issue();
        issue.setTitle("Test Issue");
        issue.setDescription("Created by test");
        issue.setStatus(IssueStatus.OPEN);
        issue.setPriority(IssuePriority.LOW);
        Issue saved = issueRepository.save(issue);
        assertThat(saved.getId()).isNotNull();
    }
}
