package org.devworks.lld.parkinglot.child;

import org.devworks.lld.parkinglot.domain.VehicleType;
import org.devworks.lld.parkinglot.parent.Vehicle;

public class Bike extends Vehicle {
  public Bike(String licensePlate) {
    super(licensePlate, VehicleType.BIKE);
  }
}
