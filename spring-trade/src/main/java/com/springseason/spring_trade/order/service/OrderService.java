package com.springseason.spring_trade.order.service;

import com.springseason.spring_trade.feed.service.MarketFeedService;
import com.springseason.spring_trade.instrument.repository.InstrumentRepository;
import com.springseason.spring_trade.order.domain.Order;
import com.springseason.spring_trade.order.dto.PlaceOrderRequest;
import com.springseason.spring_trade.order.enums.OrderStatus;
import com.springseason.spring_trade.order.enums.OrderType;
import com.springseason.spring_trade.order.enums.Variety;
import com.springseason.spring_trade.order.repository.OrderRepository;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
  private final OrderRepository orders;
  private final InstrumentRepository instruments;
  private final MarketFeedService feed;

  public OrderService(
      OrderRepository orders, InstrumentRepository instruments, MarketFeedService feed) {
    this.orders = orders;
    this.instruments = instruments;
    this.feed = feed;
  }

  @Transactional
  public Order place(String userId, Variety variety, PlaceOrderRequest request) {
    var ins =
        instruments
            .findByTradingSymbolContainingIgnoreCaseOrNameContainingIgnoreCase(
                request.tradingSymbol(), request.tradingSymbol(), PageRequest.of(0, 1))
            .stream()
            .findFirst()
            .orElseThrow(
                () ->
                    new IllegalArgumentException("Unknown instrument " + request.tradingSymbol()));

    Order o =
        new Order(
            generateId(),
            userId,
            ins.getInstrumentToken(),
            ins.getTradingSymbol(),
            request.exchange(),
            variety,
            request.transactionType(),
            request.orderType(),
            request.product(),
            request.validity(),
            request.quantity(),
            request.price(),
            request.triggerPrice(),
            request.disclosedQuantity(),
            request.tag());

    validate(o);
    decideInitialStatus(o);
    return orders.save(o);
  }

  private void validate(Order o) {
    if (o.getOrderType() == OrderType.LIMIT && o.getPrice() == null)
      throw new IllegalStateException("LIMIT order needs a price");
    if ((o.getOrderType() == OrderType.SL || o.getOrderType() == OrderType.SL_M)
        && o.getTriggerPrice() == null)
      throw new IllegalStateException("SL order needs a trigger_price");
    // TODO funds/margin check goes here
  }

  private void decideInitialStatus(Order o) {
    switch (o.getOrderType()) {
      case MARKET -> fill(o, feed.ltp(o.getInstrumentToken()));
      case LIMIT -> o.setStatus(OrderStatus.OPEN);
      case SL, SL_M -> o.setStatus(OrderStatus.TRIGGER_PENDING);
    }
  }

  /** Marks the order fully filled at `price` and records a trade. */
  void fill(Order o, BigDecimal price) {
    o.setStatus(OrderStatus.COMPLETE);
    o.setFilledQuantity(o.getQuantity());
    o.setPendingQuantity(0);
    o.setAveragePrice(price);
    o.setExchangeTimestamp(Instant.now());
  }

  @Transactional
  public Order cancel(String userId, String orderId) {
    Order o = ownedOrder(userId, orderId);
    if (o.getStatus() == OrderStatus.OPEN || o.getStatus() == OrderStatus.TRIGGER_PENDING) {
      o.setStatus(OrderStatus.CANCELLED);
      o.setCancelledQuantity(o.getPendingQuantity());
      o.setPendingQuantity(0);
      return orders.save(o);
    }
    throw new IllegalStateException("cannot cancel order in status " + o.getStatus());
  }

  @Transactional(readOnly = true)
  public List<Order> orderBook(String userId) {
    return orders.findByUserIdOrderByOrderTimestampDesc(userId);
  }

  private Order ownedOrder(String userId, String orderId) {
    Order o =
        orders.findById(orderId).orElseThrow(() -> new IllegalStateException("order not found"));
    if (!o.getUserId().equals(userId)) throw new IllegalStateException("not your order");
    return o;
  }

  private String generateId() {
    return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
  }
}
