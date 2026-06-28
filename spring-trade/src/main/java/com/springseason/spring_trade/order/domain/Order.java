package com.springseason.spring_trade.order.domain;

import com.springseason.spring_trade.order.enums.*;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "orders")
public class Order {

  @Id private String orderId;

  @Column(nullable = false)
  private String userId;

  @Column(nullable = false)
  private long instrumentToken;

  @Column(nullable = false)
  private String tradingSymbol;

  @Column(nullable = false)
  private String exchange;

  @Enumerated(EnumType.STRING)
  private Variety variety;

  @Enumerated(EnumType.STRING)
  private TransactionType transactionType;

  @Enumerated(EnumType.STRING)
  private OrderType orderType;

  @Enumerated(EnumType.STRING)
  private Product product;

  @Enumerated(EnumType.STRING)
  private Validity validity;

  @Enumerated(EnumType.STRING)
  private OrderStatus status;

  private int quantity;
  private int filledQuantity;
  private int pendingQuantity;
  private int cancelledQuantity;
  private int disclosedQuantity;

  private BigDecimal price;
  private BigDecimal triggerPrice;
  private BigDecimal averagePrice;

  private String statusMessage;
  private String tag;
  private Instant orderTimestamp;
  private Instant exchangeTimestamp;

  @Version private long version;

  protected Order() {}

  public Order(
      String orderId,
      String userId,
      long instrumentToken,
      String tradingSymbol,
      String exchange,
      Variety variety,
      TransactionType transactionType,
      OrderType orderType,
      Product product,
      Validity validity,
      int quantity,
      BigDecimal price,
      BigDecimal triggerPrice,
      int disclosedQuantity,
      String tag) {
    this.orderId = orderId;
    this.userId = userId;
    this.instrumentToken = instrumentToken;
    this.tradingSymbol = tradingSymbol;
    this.exchange = exchange;
    this.variety = variety;
    this.transactionType = transactionType;
    this.orderType = orderType;
    this.product = product;
    this.validity = validity;

    this.quantity = quantity;
    this.pendingQuantity = quantity;
    this.filledQuantity = 0;
    this.cancelledQuantity = 0;
    this.disclosedQuantity = disclosedQuantity;

    this.price = price;
    this.triggerPrice = triggerPrice;
    this.averagePrice = null;

    this.tag = tag;
    this.orderTimestamp = Instant.now();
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

  public String getTradingSymbol() {
    return tradingSymbol;
  }

  public void setTradingSymbol(String tradingSymbol) {
    this.tradingSymbol = tradingSymbol;
  }

  public String getExchange() {
    return exchange;
  }

  public void setExchange(String exchange) {
    this.exchange = exchange;
  }

  public Variety getVariety() {
    return variety;
  }

  public void setVariety(Variety variety) {
    this.variety = variety;
  }

  public TransactionType getTransactionType() {
    return transactionType;
  }

  public void setTransactionType(TransactionType transactionType) {
    this.transactionType = transactionType;
  }

  public OrderType getOrderType() {
    return orderType;
  }

  public void setOrderType(OrderType orderType) {
    this.orderType = orderType;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }

  public Validity getValidity() {
    return validity;
  }

  public void setValidity(Validity validity) {
    this.validity = validity;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public void setStatus(OrderStatus status) {
    this.status = status;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public int getFilledQuantity() {
    return filledQuantity;
  }

  public void setFilledQuantity(int filledQuantity) {
    this.filledQuantity = filledQuantity;
  }

  public int getPendingQuantity() {
    return pendingQuantity;
  }

  public void setPendingQuantity(int pendingQuantity) {
    this.pendingQuantity = pendingQuantity;
  }

  public int getCancelledQuantity() {
    return cancelledQuantity;
  }

  public void setCancelledQuantity(int cancelledQuantity) {
    this.cancelledQuantity = cancelledQuantity;
  }

  public int getDisclosedQuantity() {
    return disclosedQuantity;
  }

  public void setDisclosedQuantity(int disclosedQuantity) {
    this.disclosedQuantity = disclosedQuantity;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public BigDecimal getTriggerPrice() {
    return triggerPrice;
  }

  public void setTriggerPrice(BigDecimal triggerPrice) {
    this.triggerPrice = triggerPrice;
  }

  public BigDecimal getAveragePrice() {
    return averagePrice;
  }

  public void setAveragePrice(BigDecimal averagePrice) {
    this.averagePrice = averagePrice;
  }

  public String getStatusMessage() {
    return statusMessage;
  }

  public void setStatusMessage(String statusMessage) {
    this.statusMessage = statusMessage;
  }

  public String getTag() {
    return tag;
  }

  public void setTag(String tag) {
    this.tag = tag;
  }

  public Instant getOrderTimestamp() {
    return orderTimestamp;
  }

  public void setOrderTimestamp(Instant orderTimestamp) {
    this.orderTimestamp = orderTimestamp;
  }

  public Instant getExchangeTimestamp() {
    return exchangeTimestamp;
  }

  public void setExchangeTimestamp(Instant exchangeTimestamp) {
    this.exchangeTimestamp = exchangeTimestamp;
  }

  public long getVersion() {
    return version;
  }

  public void setVersion(long version) {
    this.version = version;
  }
}
