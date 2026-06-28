package com.springseason.spring_trade.instrument.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Tradable instrument from the master")
public record InstrumentDto(
    @Schema(description = "Numeric instrument token", example = "256265") long instrumentToken,
    @Schema(description = "Trading symbol", example = "INFY") String tradingSymbol,
    @Schema(description = "Full name", example = "Infosys Ltd") String name,
    @Schema(description = "Exchange", example = "NSE") String exchange,
    @Schema(description = "Segment", example = "NSE") String segment,
    @Schema(description = "Instrument type", example = "EQ") String instrumentType,
    @Schema(description = "Minimum price increment", example = "0.05") BigDecimal tickSize,
    @Schema(description = "Lot size", example = "1") int lotSize) {}
