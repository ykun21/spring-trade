package com.springseason.spring_trade.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Issued session with JWT access token")
public record SessionResponse(
    @Schema(description = "Login id", example = "AB1234") String userId,
    @Schema(description = "Contact email", example = "ada@example.com") String email,
    @Schema(description = "Display name", example = "Ada Lovelace") String userName,
    @Schema(description = "Signed JWT; send as 'Authorization: Bearer <token>'") String accessToken,
    @Schema(description = "Token scheme", example = "Bearer") String tokenType,
    @Schema(description = "Token lifetime in seconds", example = "28800") long expiresInSeconds) {}
