package com.example.githubrepos.service;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.example.githubrepos.dto.RepoDto;

@Service
public class GithubService 
{
    private final RestTemplate restTemplate;
    private final String githubApiUrl;

    public GithubService(RestTemplate restTemplate, @Value("${github.api.url}") String githubApiUrl) 
    {
        this.restTemplate = restTemplate;
        this.githubApiUrl = githubApiUrl;
    }

    public List<RepoDto> getUserRepos(String username) 
    {
    try 
    {
        String reposUrl = githubApiUrl + "/users/" + username + "/repos";
        ResponseEntity<GithubRepo[]> reposResponse = restTemplate.getForEntity(reposUrl, GithubRepo[].class);

        return Arrays.stream(Objects.requireNonNull(reposResponse.getBody()))
                .filter(repo -> !repo.fork())
                .map(repo -> {
                    String branchesUrl = githubApiUrl + "/repos/" + repo.owner().login() + "/" + repo.name() + "/branches";
                    ResponseEntity<GithubBranch[]> branchesResponse = restTemplate.getForEntity(branchesUrl, GithubBranch[].class);

                    List<RepoDto.BranchDto> branches = Arrays.stream(Objects.requireNonNull(branchesResponse.getBody()))
                        .map(branch -> new RepoDto.BranchDto(branch.name(), branch.commit().sha()))
                        .collect(Collectors.toList());

                    return new RepoDto(repo.name(), repo.owner().login(), branches);
                })
                .collect(Collectors.toList());
    } 
    catch (HttpClientErrorException e) 
    {
        if (e.getStatusCode() == HttpStatus.NOT_FOUND) 
        {
            throw new RuntimeException("User not found");
        }
        throw e;
    }
}
    private record GithubRepo(String name, boolean fork, GithubOwner owner) {}
    private record GithubOwner(String login) {}
    private record GithubBranch(String name, GithubCommit commit) {}
    private record GithubCommit(String sha) {}
}