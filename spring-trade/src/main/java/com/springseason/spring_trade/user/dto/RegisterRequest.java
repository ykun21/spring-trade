package com.springseason.spring_trade.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "New-user registration payload")
public record RegisterRequest(
    @Schema(description = "Unique login id", example = "AB1234", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String userId,
    @Schema(description = "Password, min 8 chars", example = "s3cretpw", minLength = 8,
            requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        @Size(min = 8)
        String password,
    @Schema(description = "Display name", example = "Ada Lovelace",
            requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String userName,
    @Schema(description = "Contact email", example = "ada@example.com")
        @Email
        String email) {}
