package org.devworks.lld.parkinglot.strategy;

import java.util.List;
import org.devworks.lld.parkinglot.domain.ParkingSpot;
import org.devworks.lld.parkinglot.domain.VehicleType;

public interface SpotAllocationStrategy {
  ParkingSpot findSpot(List<ParkingSpot> spot, VehicleType type);
}
