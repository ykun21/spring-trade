package com.springseason.spring_trade.feed.service;

import com.springseason.spring_trade.feed.dto.Quote;
import com.springseason.spring_trade.feed.dto.Tick;
import com.springseason.spring_trade.instrument.repository.InstrumentRepository;
import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MarketFeedService {

  private final Map<Long, BigDecimal> ltp = new ConcurrentHashMap<Long, BigDecimal>();
  private final Map<Long, BigDecimal> open = new ConcurrentHashMap<Long, BigDecimal>();
  private final InstrumentRepository instruments;

  private final TickPublisher publisher;

  public MarketFeedService(InstrumentRepository instruments, TickPublisher publisher) {
    this.instruments = instruments;
    this.publisher = publisher;
  }

  @PostConstruct
  void seedStartPrices() {
    System.out.println("Instrument count = " + instruments.count());
    instruments
        .findAll()
        .forEach(
            (i) -> {
              BigDecimal start =
                  BigDecimal.valueOf(500 + ThreadLocalRandom.current().nextInt(3000));
              ltp.put(i.getInstrumentToken(), start);
              open.put(i.getInstrumentToken(), start);
            });
  }

  @Scheduled(fixedRate = 1000)
  void tick() {
    ltp.replaceAll(
        (t, p) -> {
          double driftPct = ThreadLocalRandom.current().nextDouble(-0.004, 0.004);
          BigDecimal next =
              p.multiply(BigDecimal.valueOf(1 + driftPct)).setScale(2, RoundingMode.HALF_UP);
          publisher.publish(new Tick(t, next, open.get(t)));
          return next;
        });
    System.out.println("Loaded " + ltp.size() + " prices");
  }

  public BigDecimal ltp(long token) {
    System.out.println(ltp);
    BigDecimal p = ltp.get(token);
    if (p == null) throw new IllegalStateException("No feed for instrument: " + token);
    return p;
  }

  public Quote quote(long token) {
    BigDecimal last = ltp.get(token);
    BigDecimal o = open.get(token);
    return new Quote(token, last, o, last, last, o);
  }
}
