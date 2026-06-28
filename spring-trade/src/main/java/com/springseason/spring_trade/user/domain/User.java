package com.springseason.spring_trade.user.domain;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(unique = true, nullable = false)
  private String userId;

  @Column(nullable = false)
  private String passwordHash;

  @Column(nullable = false)
  private String userName;

  @Column(nullable = false)
  private String email;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  protected User() {}

  public User(String userId, String userName, String email, String passwordHash) {
    this.userId = userId;
    this.userName = userName;
    this.email = email;
    this.passwordHash = passwordHash;
  }

  public UUID getId() {
    return id;
  }

  public String getUserId() {
    return userId;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public String getUserName() {
    return userName;
  }

  public String getEmail() {
    return email;
  }
}
