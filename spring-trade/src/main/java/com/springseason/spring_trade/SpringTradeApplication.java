package com.springseason.spring_trade;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.scheduling.annotation.EnableScheduling
public class SpringTradeApplication {

  public static void main(String[] args) {
    SpringApplication.run(SpringTradeApplication.class, args);
  }
}
