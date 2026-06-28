package com.springseason.spring_trade.common.controller;

import com.springseason.spring_trade.common.dto.PingResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.Instant;

/** Public health/liveness probes. Useful for uptime checks and smoke tests. */
@Tag(name = "Health", description = "Liveness and echo probes (no auth required)")
@RestController
@RequestMapping("api/v1")
class PingController {

  @Operation(summary = "Liveness probe", description = "Returns a static ok status and server time.")
  @ApiResponse(responseCode = "200", description = "Service is up")
  @SecurityRequirements // public
  @GetMapping("/ping")
  PingResponse ping() {
    return new PingResponse("ok", "Trade", Instant.now());
  }

  @Operation(summary = "Echo", description = "Returns the supplied message back, with server time.")
  @ApiResponse(responseCode = "200", description = "Echoed message")
  @SecurityRequirements // public
  @GetMapping("/echo")
  PingResponse echo(
      @Parameter(description = "Text to echo back", example = "Hello")
          @RequestParam(defaultValue = "Hello")
          String message) {
    return new PingResponse(message, "Trade", Instant.now());
  }
}
