package com.springseason.spring_trade.feed.controller;

import com.springseason.spring_trade.feed.dto.Quote;
import com.springseason.spring_trade.feed.service.MarketFeedService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Market-data reads from the simulated feed. All endpoints require a bearer token.
 *
 * <p>Identify the instrument by its numeric {@code instrument} token (see the Instruments API).
 */
@Tag(name = "Quotes", description = "Last-traded-price and OHLC snapshots from the market feed")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/v1/quote")
class QuoteController {
  private final MarketFeedService feed;

  QuoteController(MarketFeedService feed) {
    this.feed = feed;
  }

  @Operation(
      summary = "Last traded price",
      description = "Returns a single-entry map {\"last_price\": <price>} for the instrument.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Latest price"),
    @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token")
  })
  @GetMapping("/ltp")
  Map<String, BigDecimal> ltp(
      @Parameter(description = "Instrument token", example = "256265", required = true)
          @RequestParam
          long instrument) {
    return Map.of("last_price", feed.ltp(instrument));
  }

  @Operation(
      summary = "Full quote",
      description = "Returns last price plus open/high/low/close for the instrument.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "OHLC quote"),
    @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token")
  })
  @GetMapping
  Quote quote(
      @Parameter(description = "Instrument token", example = "256265", required = true)
          @RequestParam
          long instrument) {
    return feed.quote(instrument);
  }
}
