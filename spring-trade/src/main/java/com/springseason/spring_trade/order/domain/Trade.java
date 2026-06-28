package com.springseason.spring_trade.order.domain;

import com.springseason.spring_trade.order.enums.TransactionType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "trades")
public class Trade {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false)
  private String orderId;

  @Column(nullable = false)
  private String userId;

  private long instrumentToken;

  @Enumerated(EnumType.STRING)
  private TransactionType transactionType;

  private int quantity;
  private BigDecimal price;
  private Instant tradedAt = Instant.now();

  protected Trade() {}

  public Trade(
      String orderId, String userId, long token, TransactionType type, int qty, BigDecimal price) {
    this.orderId = orderId;
    this.userId = userId;
    this.instrumentToken = token;
    this.transactionType = type;
    this.quantity = qty;
    this.price = price;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public String getUserId() {
    return userId;
  }

  public void setUserId(String userId) {
    this.userId = userId;
  }

  public long getInstrumentToken() {
    return instrumentToken;
  }

  public void setInstrumentToken(long instrumentToken) {
    this.instrumentToken = instrumentToken;
  }

  public TransactionType getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(TransactionType transactionType) {
    this.transactionType = transactionType;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public Instant getTradedAt() {
    return tradedAt;
  }

  public void setTradedAt(Instant tradedAt) {
    this.tradedAt = tradedAt;
  }
}
