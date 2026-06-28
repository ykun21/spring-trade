package com.springseason.spring_trade.common.controller;

import com.springseason.spring_trade.user.dto.LoginRequest;
import com.springseason.spring_trade.user.dto.RegisterRequest;
import com.springseason.spring_trade.user.dto.SessionResponse;
import com.springseason.spring_trade.user.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

/**
 * Authentication and session endpoints (Kite Connect's {@code /session/*} family).
 *
 * <p>Register and login are public and return a signed JWT. Send that token as
 * {@code Authorization: Bearer <token>} on every other API call.
 */
@Tag(name = "Session", description = "Register, login and issue JWT access tokens")
@RestController
@RequestMapping("/session")
class AuthController {
  final AuthService auth;

  public AuthController(AuthService auth) {
    this.auth = auth;
  }

  @Operation(
      summary = "Register a new user",
      description =
          "Creates a user and immediately issues a JWT session. The userId must be unique. "
              + "Fields are bound from form/query params, not a JSON body.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "User created, session token issued"),
    @ApiResponse(responseCode = "400", description = "Validation failed (missing/short fields)"),
    @ApiResponse(responseCode = "409", description = "userId already taken")
  })
  @SecurityRequirements // public: clears the global bearerAuth requirement
  @PostMapping("/register")
  SessionResponse register(@Valid RegisterRequest req) {
    return auth.register(req);
  }

  @Operation(
      summary = "Log in",
      description =
          "Validates credentials and issues a JWT session. "
              + "Fields are bound from form/query params, not a JSON body.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Credentials valid, session token issued"),
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
  })
  @SecurityRequirements // public: clears the global bearerAuth requirement
  @PostMapping("/login")
  SessionResponse login(@Valid LoginRequest req) {
    return auth.login(req);
  }

  @Operation(
      summary = "Current session profile",
      description = "Echoes the authenticated user resolved from the bearer token.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Authenticated user name"),
    @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token")
  })
  @SecurityRequirement(name = "bearerAuth")
  @PostMapping("/profile")
  String profile(Principal principal) {
    return "Logged in as " + principal.getName();
  }
}
