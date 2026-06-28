package com.springseason.spring_trade.order.enums;

public enum OrderType {
  MARKET,
  LIMIT,
  SL,
  SL_M
} // SL_M serialized as "SL-M" via @JsonValue if needed
