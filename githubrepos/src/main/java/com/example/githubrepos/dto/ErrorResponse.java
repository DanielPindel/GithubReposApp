package com.example.githubrepos.dto;

public record ErrorResponse(
        int status,
        String message
) {}