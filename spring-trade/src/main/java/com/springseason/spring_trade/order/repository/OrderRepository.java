package com.springseason.spring_trade.order.repository;

import com.springseason.spring_trade.order.domain.Order;
import com.springseason.spring_trade.order.enums.OrderStatus;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
  List<Order> findByUserIdOrderByOrderTimestampDesc(String userId);

  List<Order> findByStatusIn(Collection<OrderStatus> statuses);
}
