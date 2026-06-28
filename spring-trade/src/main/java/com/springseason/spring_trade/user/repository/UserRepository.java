package com.springseason.spring_trade.user.repository;

import com.springseason.spring_trade.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
  Optional<User> findUserByUserId(String userId);

  boolean existsByUserId(String userId);
}
