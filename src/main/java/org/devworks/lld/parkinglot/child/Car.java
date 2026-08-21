package org.devworks.lld.parkinglot.child;

import org.devworks.lld.parkinglot.domain.VehicleType;
import org.devworks.lld.parkinglot.parent.Vehicle;

public class Car extends Vehicle {
  public Car(String licensePlate) {
    super(licensePlate, VehicleType.CAR);
  }
}
