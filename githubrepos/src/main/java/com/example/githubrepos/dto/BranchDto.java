package com.example.githubrepos.dto;

public record BranchDto(
        String name,
        String lastCommitSha
) {}