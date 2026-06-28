package com.springseason.spring_trade.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Login credentials")
public record LoginRequest(
    @Schema(description = "Login id", example = "AB1234", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String userId,
    @Schema(description = "Account password", example = "s3cretpw",
            requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String password) {}
