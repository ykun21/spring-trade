package com.springseason.spring_trade.feed.service;

import com.springseason.spring_trade.feed.dto.Tick;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class TickPublisher {
  private final SimpMessagingTemplate template;

  public TickPublisher(SimpMessagingTemplate template) {
    this.template = template;
  }

  public void publish(Tick tick) {
    template.convertAndSend("/topic/ticks/" + tick.instrumentToken(), tick);
  }
}

