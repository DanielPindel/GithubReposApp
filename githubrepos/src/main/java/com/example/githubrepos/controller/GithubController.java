package com.example.githubrepos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.githubrepos.dto.ErrorResponse;
import com.example.githubrepos.dto.RepoDto;
import com.example.githubrepos.service.GithubService;

@RestController
@RequestMapping("/api/github")
public class GithubController 
{
    private final GithubService githubService;

    public GithubController(GithubService githubService) 
    {
        this.githubService = githubService;
    }

    @GetMapping("/users/{username}/repos")
    public ResponseEntity<?> getUserRepos(@PathVariable String username) 
    {
        try 
        {
            List<RepoDto> repos = githubService.getUserRepos(username);
            return ResponseEntity.ok(repos);
        } 
        catch (RuntimeException e) 
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(HttpStatus.NOT_FOUND.value(), e.getMessage()));
        }
    }
}