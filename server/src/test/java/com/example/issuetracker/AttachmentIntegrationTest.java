package com.example.issuetracker;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {
                "spring.datasource.url=jdbc:h2:mem:issuetracker;DB_CLOSE_DELAY=-1",
                "spring.datasource.driver-class-name=org.h2.Driver",
                "spring.datasource.username=sa",
                "spring.datasource.password="
        })
@ActiveProfiles("h2")
@AutoConfigureMockMvc
public class AttachmentIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createIssueUploadAndDownloadAttachment() throws Exception {
        // Create issue
        String req = "{\"title\":\"IT Test\",\"description\":\"Integration test\",\"status\":\"OPEN\",\"priority\":\"LOW\"}";
        String create = mvc.perform(post("/api/issues")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(req))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode created = mapper.readTree(create);
        Long issueId = created.get("id").asLong();
        assertThat(issueId).isNotNull();

        // Upload attachment
        MockMultipartFile file = new MockMultipartFile("files", "itest.txt", "text/plain", "hello world".getBytes());
        mvc.perform(multipart("/api/issues/" + issueId + "/attachments").file(file))
                .andExpect(status().isOk());

        // List attachments
        String list = mvc.perform(get("/api/issues/" + issueId + "/attachments"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        JsonNode arr = mapper.readTree(list);
        assertThat(arr.isArray()).isTrue();
        assertThat(arr.size()).isGreaterThan(0);
        Long attId = arr.get(0).get("id").asLong();

        // Download attachment
        byte[] downloaded = mvc.perform(get("/api/attachments/" + attId + "/download"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsByteArray();
        assertThat(new String(downloaded)).contains("hello world");
    }
}
