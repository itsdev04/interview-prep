package org.devworks.lld.parkinglot.domain;

public class ParkingSpot {
  private final String spotId;
  private final SpotType spotType;
  private boolean isOccupied = false;

  public ParkingSpot(String spotId, SpotType spotType) {
    this.spotId = spotId;
    this.spotType = spotType;
  }

  public synchronized boolean occupy() {
    if (isOccupied) return false;
    isOccupied = true;
    return true;
  }

  public synchronized void vacate() {
    isOccupied = false;
  }

  public String getSpotId() {
    return spotId;
  }

  public SpotType getSpotType() {
    return spotType;
  }

  public boolean isOccupied() {
    return isOccupied;
  }
}
