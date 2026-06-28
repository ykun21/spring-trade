package com.springseason.spring_trade.feed.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Streamed market tick (pushed over STOMP /topic)")
public record Tick(
    @Schema(description = "Instrument token", example = "256265") long instrumentToken,
    @Schema(description = "Last traded price", example = "1543.25") BigDecimal lastPrice,
    @Schema(description = "Session open price", example = "1530.00") BigDecimal openPrice) {}
