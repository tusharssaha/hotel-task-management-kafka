package com.hotelops.housekeeping.dto;

import java.util.List;
import lombok.Data;

@Data
public class RoomServiceRequestDto {

  private int roomNumber;
  private String floor;
  private String description;
  private String note;
  private List<String> guestRequirement;
}
