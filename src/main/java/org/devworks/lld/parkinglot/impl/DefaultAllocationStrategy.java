package org.devworks.lld.parkinglot.impl;

import java.util.List;
import org.devworks.lld.parkinglot.domain.ParkingSpot;
import org.devworks.lld.parkinglot.domain.SpotType;
import org.devworks.lld.parkinglot.domain.VehicleType;
import org.devworks.lld.parkinglot.strategy.SpotAllocationStrategy;

public class DefaultAllocationStrategy implements SpotAllocationStrategy {

  @Override
  public ParkingSpot findSpot(List<ParkingSpot> spots, VehicleType type) {
    SpotType requiredSpotType = mapToSpotType(type);

    for (ParkingSpot spot : spots) {
      if (!spot.isOccupied() && spot.getSpotType() == requiredSpotType) {
        return spot;
      }
    }
    return null;
  }

  private SpotType mapToSpotType(VehicleType vehicleType) {
    switch (vehicleType) {
      case BIKE:
        return SpotType.SMALL;
      case CAR:
        return SpotType.MEDIUM;
      case TRUCK:
        return SpotType.LARGE;
      default:
        throw new IllegalArgumentException("Unsupported vehicle type: " + vehicleType);
    }
  }
}
