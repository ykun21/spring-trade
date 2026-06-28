//package com.springseason.spring_trade.instrument;
//
//import com.springseason.spring_trade.instrument.domain.Instrument;
//import com.springseason.spring_trade.instrument.repository.InstrumentRepository;
//import java.math.BigDecimal;
//import java.util.List;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//class InstrumentSeeder implements CommandLineRunner {
//
//  private final InstrumentRepository repository;
//
//  InstrumentSeeder(InstrumentRepository repo) {
//    this.repository = repo;
//  }
//
//  @Override
//  public void run(String... args) throws Exception {
//    System.out.println("Seeder starting...");
//    System.out.println("Before count = " + repository.count());
//    if (repository.count() > 0) return;
//
//    var tick = new BigDecimal(0.5);
//    repository.saveAll(
//        List.of(
//            new Instrument(408065L, "INFY", "INFOSYS", "NSE", "NSE", "EQ", tick, 1),
//            new Instrument(738561L, "RELIANCE", "RELIANCE IND", "NSE", "NSE", "EQ", tick, 1),
//            new Instrument(341249L, "HDFCBANK", "HDFC BANK", "NSE", "NSE", "EQ", tick, 1),
//            new Instrument(2953217L, "TCS", "TATA CONSULT", "NSE", "NSE", "EQ", tick, 1),
//            new Instrument(225537L, "AXISBANK", "AXIS BANK", "NSE", "NSE", "EQ", tick, 1)));
//    System.out.println("After count = " + repository.count());
//  }
//}
