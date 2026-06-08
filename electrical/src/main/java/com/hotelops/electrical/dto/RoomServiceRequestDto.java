package com.hotelops.electrical.dto;

import java.util.List;

//@Data
public class RoomServiceRequestDto {

  private int roomNumber;
  private String floor;
  private String description;
  private String note;
  private List<String> guestRequirement;

  public int getRoomNumber() {
    return roomNumber;
  }

  public void setRoomNumber(int roomNumber) {
    this.roomNumber = roomNumber;
  }

  public String getFloor() {
    return floor;
  }

  public void setFloor(String floor) {
    this.floor = floor;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getNote() {
    return note;
  }

  public void setNote(String note) {
    this.note = note;
  }

  public List<String> getGuestRequirement() {
    return guestRequirement;
  }

  public void setGuestRequirement(List<String> guestRequirement) {
    this.guestRequirement = guestRequirement;
  }
}
