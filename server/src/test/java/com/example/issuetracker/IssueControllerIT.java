package com.example.issuetracker;

import com.example.issuetracker.dto.IssueRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("h2")
public class IssueControllerIT {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate rest;

    @Test
    public void createAndGetIssue() {
        String url = "http://localhost:" + port + "/api/issues";
        IssueRequest req = new IssueRequest();
        req.setTitle("IT test issue");
        req.setDescription("Integration test");
        req.setStatus("Open");
        req.setPriority("Low");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<IssueRequest> e = new HttpEntity<>(req, headers);
        ResponseEntity<String> r = rest.postForEntity(url, e, String.class);
        assertThat(r.getStatusCode().is2xxSuccessful()).isTrue();
    }
}
