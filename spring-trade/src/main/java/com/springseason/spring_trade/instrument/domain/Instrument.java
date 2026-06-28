package com.springseason.spring_trade.instrument.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "instruments", indexes = @Index(columnList = "tradingSymbol"))
public class Instrument {

  @Id private Long instrumentToken;

  @Column(nullable = false)
  private String tradingSymbol;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String exchange;

  @Column(nullable = false)
  private String segment;

  @Column(nullable = false)
  private String instrumentType;

  private BigDecimal tickSize;

  private Integer lotSize;

  protected Instrument() {}

  public Instrument(
      Long instrumentToken,
      String tradingSymbol,
      String name,
      String exchange,
      String segment,
      String instrumentType,
      BigDecimal tickSize,
      Integer lotSize) {
    this.instrumentToken = instrumentToken;
    this.tradingSymbol = tradingSymbol;
    this.name = name;
    this.exchange = exchange;
    this.segment = segment;
    this.instrumentType = instrumentType;
    this.tickSize = tickSize;
    this.lotSize = lotSize;
  }

  public Long getInstrumentToken() {
    return instrumentToken;
  }

  public String getTradingSymbol() {
    return tradingSymbol;
  }

  public String getName() {
    return name;
  }

  public String getExchange() {
    return exchange;
  }

  public String getSegment() {
    return segment;
  }

  public String getInstrumentType() {
    return instrumentType;
  }

  public BigDecimal getTickSize() {
    return tickSize;
  }

  public Integer getLotSize() {
    return lotSize;
  }
}
