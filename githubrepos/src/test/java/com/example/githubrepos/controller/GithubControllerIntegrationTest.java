package com.example.githubrepos.controller;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.githubrepos.GithubreposApplication;

@SpringBootTest(
        classes = GithubreposApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class GithubControllerIntegrationTest 
{
    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getUserRepos_shouldReturnReposWithBranchesForExistingUser() 
    {
        String username = "octocat";

        ResponseEntity<List> response = restTemplate.getForEntity("/api/github/users/" + username + "/repos", List.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isEmpty());

        Map<?, ?> firstRepo = (Map<?, ?>) response.getBody().get(0);
        assertNotNull(firstRepo.get("repositoryName"));
        assertNotNull(firstRepo.get("ownerLogin"));
        assertNotNull(firstRepo.get("branches"));
        assertFalse(((List<?>) firstRepo.get("branches")).isEmpty());
    }
}