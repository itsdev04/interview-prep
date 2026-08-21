package org.devworks.lld.parkinglot.child;

import org.devworks.lld.parkinglot.domain.VehicleType;
import org.devworks.lld.parkinglot.parent.Vehicle;

public class Truck extends Vehicle {
  public Truck(String licensePlate) {
    super(licensePlate, VehicleType.TRUCK);
  }
}
