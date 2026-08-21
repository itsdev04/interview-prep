package org.devworks.lld.parkinglot.strategy;

import java.time.LocalDateTime;
import org.devworks.lld.parkinglot.domain.Ticket;

public interface PricingStrategy {
  double calculateFee(Ticket ticket, LocalDateTime exitTime);
}
