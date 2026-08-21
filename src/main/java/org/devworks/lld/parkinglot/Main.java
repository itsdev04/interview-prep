package org.devworks.lld.parkinglot;

import org.devworks.lld.parkinglot.child.Bike;
import org.devworks.lld.parkinglot.child.Car;
import org.devworks.lld.parkinglot.child.Truck;
import org.devworks.lld.parkinglot.domain.ParkingSpot;
import org.devworks.lld.parkinglot.domain.SpotType;
import org.devworks.lld.parkinglot.domain.Ticket;
import org.devworks.lld.parkinglot.parent.Vehicle;

public class Main {
  public static void main(String[] args) {
    // Initialize Parking Lot
    ParkingLot lot = ParkingLot.getInstance();

    // Add Spots (1 Small, 1 Medium, 1 Large)
    lot.addSpot(new ParkingSpot("S-101", SpotType.SMALL));
    lot.addSpot(new ParkingSpot("M-201", SpotType.MEDIUM));
    lot.addSpot(new ParkingSpot("L-301", SpotType.LARGE));

    System.out.println("=== PARKING VEHICLES ===");
    Vehicle bike1 = new Bike("KA-01-BK-1234");
    Vehicle car1 = new Car("KA-05-CR-5678");
    Vehicle car2 = new Car("KA-05-CR-9999"); // Second car (No spot available)
    Vehicle truck1 = new Truck("KA-51-TR-0001");

    Ticket t1 = lot.parkVehicle(bike1);
    Ticket t2 = lot.parkVehicle(car1);
    Ticket t3 = lot.parkVehicle(car2); // Should fail
    Ticket t4 = lot.parkVehicle(truck1);

    System.out.println("\n=== UNPARKING VEHICLES ===");
    if (t2 != null) {
      lot.unparkVehicle(t2.getTicketId());
    }

    System.out.println("\n=== RETRYING PARKING AFTER UNPARK ===");
    // Now car2 can take the freed medium spot M-201
    Ticket t5 = lot.parkVehicle(car2);
  }
}
