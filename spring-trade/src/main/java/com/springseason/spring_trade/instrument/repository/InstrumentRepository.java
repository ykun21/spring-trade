package com.springseason.spring_trade.instrument.repository;

import com.springseason.spring_trade.instrument.domain.Instrument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstrumentRepository extends JpaRepository<Instrument, Long> {

  Page<Instrument> findByTradingSymbolContainingIgnoreCaseOrNameContainingIgnoreCase(
      String tradingSymbol, String name, Pageable pageable);
}
