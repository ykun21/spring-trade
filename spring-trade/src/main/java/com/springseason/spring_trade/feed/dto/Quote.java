package com.springseason.spring_trade.feed.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Price snapshot: last traded price plus OHLC for the session")
public record Quote(
    @Schema(description = "Instrument token", example = "256265") long instrumentToken,
    @Schema(description = "Last traded price", example = "1543.25") BigDecimal lastPrice,
    @Schema(description = "Session open", example = "1530.00") BigDecimal open,
    @Schema(description = "Session high", example = "1555.80") BigDecimal high,
    @Schema(description = "Session low", example = "1528.10") BigDecimal low,
    @Schema(description = "Previous close", example = "1531.40") BigDecimal close) {}
