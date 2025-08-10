package com.example.githubrepos.dto;

import java.util.List;

public record RepoDto(
        String repositoryName,
        String ownerLogin,
        List<BranchDto> branches
) {
    public record BranchDto(
            String name,
            String lastCommitSha
    ) {}
}