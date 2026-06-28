package com.springseason.spring_trade.user.service;

import com.springseason.spring_trade.user.repository.UserRepository;
import com.springseason.spring_trade.user.domain.User;
import com.springseason.spring_trade.user.dto.LoginRequest;
import com.springseason.spring_trade.user.dto.RegisterRequest;
import com.springseason.spring_trade.user.dto.SessionResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AuthService {
  private final UserRepository users;
  private final JwtEncoder jwtEncoder;
  private final PasswordEncoder encoder;
  private final long ttlMinutes;

  public AuthService(
      UserRepository userRepository,
      JwtEncoder jwtEncoder,
      PasswordEncoder encoder,
      @Value("${app.jwt.ttl-minutes}") long ttlMinutes) {
    this.users = userRepository;
    this.jwtEncoder = jwtEncoder;
    this.encoder = encoder;
    this.ttlMinutes = ttlMinutes;
  }

  public SessionResponse register(@NonNull RegisterRequest req) {
    if (users.existsByUserId(req.userId())) {
      throw new IllegalStateException("UserId is already taken");
    }

    User u = new User(req.userId(), req.userName(), req.email(), encoder.encode(req.password()));
    users.save(u);
    return issue(u);
  }

  public SessionResponse login(LoginRequest req) {
    User u =
        users
            .findUserByUserId(req.userId())
            .filter((x) -> encoder.matches(req.password(), x.getPasswordHash()))
            .orElseThrow(() -> new IllegalStateException("Invalid credentials"));
    return issue(u);
  }

  public SessionResponse issue(@NonNull User u) {
    Instant now = Instant.now();
    long ttlSeconds = ttlMinutes * 60;
    var claims =
        JwtClaimsSet.builder()
            .issuer("trade")
            .issuedAt(now)
            .expiresAt(now.plus(ttlMinutes, ChronoUnit.MINUTES))
            .subject(u.getUserId())
            .claim("name", u.getUserName())
            .build();
    var header = JwsHeader.with(MacAlgorithm.HS256).build();
    String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    return new SessionResponse(
        u.getUserId(), u.getEmail(), u.getEmail(), token, "Bearer", ttlSeconds);
  }
}
