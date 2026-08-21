package org.devworks.lld.parkinglot.impl;

import java.time.Duration;
import java.time.LocalDateTime;
import org.devworks.lld.parkinglot.domain.Ticket;
import org.devworks.lld.parkinglot.strategy.PricingStrategy;

public class HourlyPricingStrategy implements PricingStrategy {

  @Override
  public double calculateFee(Ticket ticket, LocalDateTime exitTime) {
    long hours = Duration.between(ticket.getEntryTime(), exitTime).toHours();
    if (hours == 0) hours = 1; // Minimum 1 hour charge

    double ratePerHour;
    switch (ticket.getVehicle().getType()) {
      case BIKE:
        ratePerHour = 10.0;
        break;
      case CAR:
        ratePerHour = 20.0;
        break;
      case TRUCK:
        ratePerHour = 50.0;
        break;
      default:
        throw new IllegalArgumentException(
            "Unsupported vehicle type: " + ticket.getVehicle().getType());
    }

    return hours * ratePerHour;
  }
}
