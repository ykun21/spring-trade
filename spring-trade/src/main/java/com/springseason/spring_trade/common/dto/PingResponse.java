package com.springseason.spring_trade.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(description = "Health/echo response")
public record PingResponse(
    @Schema(description = "Status or echoed message", example = "ok") String status,
    @Schema(description = "Application name", example = "Trade") String app,
    @Schema(description = "Server time (UTC)", example = "2026-06-28T10:15:30Z") Instant serverTime) {}
