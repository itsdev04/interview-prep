package org.devworks.lld.parkinglot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.devworks.lld.parkinglot.domain.ParkingSpot;
import org.devworks.lld.parkinglot.domain.Ticket;
import org.devworks.lld.parkinglot.impl.DefaultAllocationStrategy;
import org.devworks.lld.parkinglot.impl.HourlyPricingStrategy;
import org.devworks.lld.parkinglot.parent.Vehicle;
import org.devworks.lld.parkinglot.strategy.PricingStrategy;
import org.devworks.lld.parkinglot.strategy.SpotAllocationStrategy;

public class ParkingLot {
  private static ParkingLot instance;
  private final List<ParkingSpot> spots = new ArrayList<>();
  private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();

  private SpotAllocationStrategy allocationStrategy;
  private PricingStrategy pricingStrategy;

  private ParkingLot() {
    this.allocationStrategy = new DefaultAllocationStrategy();
    this.pricingStrategy = new HourlyPricingStrategy();
  }

  public static synchronized ParkingLot getInstance() {
    if (instance == null) {
      instance = new ParkingLot();
    }
    return instance;
  }

  public void addSpot(ParkingSpot spot) {
    spots.add(spot);
  }

  public synchronized Ticket parkVehicle(Vehicle vehicle) {
    ParkingSpot availableSpot = allocationStrategy.findSpot(spots, vehicle.getType());
    if (availableSpot == null) {
      System.out.println(
          "❌ Parking Full for " + vehicle.getType() + " [" + vehicle.getLicensePlate() + "]");
      return null;
    }

    if (availableSpot.occupy()) {
      String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8);
      Ticket ticket = new Ticket(ticketId, vehicle, availableSpot);
      activeTickets.put(ticketId, ticket);

      System.out.println(
          "✅ "
              + vehicle.getType()
              + " ["
              + vehicle.getLicensePlate()
              + "] parked at Spot: "
              + availableSpot.getSpotId()
              + " (Ticket: "
              + ticketId
              + ")");
      return ticket;
    }

    return null;
  }

  public synchronized double unparkVehicle(String ticketId) {
    Ticket ticket = activeTickets.remove(ticketId);
    if (ticket == null) {
      System.out.println("❌ Invalid Ticket ID: " + ticketId);
      return 0.0;
    }

    ticket.getSpot().vacate();
    double fee = pricingStrategy.calculateFee(ticket, LocalDateTime.now());

    System.out.println(
        "🚗 Vehicle ["
            + ticket.getVehicle().getLicensePlate()
            + "] unparked from Spot: "
            + ticket.getSpot().getSpotId()
            + " | Total Fee: $"
            + fee);
    return fee;
  }

  public void setAllocationStrategy(SpotAllocationStrategy strategy) {
    this.allocationStrategy = strategy;
  }

  public void setPricingStrategy(PricingStrategy strategy) {
    this.pricingStrategy = strategy;
  }
}
