package com.hotelops.manager.dto;

import java.util.List;
import lombok.Data;

@Data
public class HousekeepingKafkaRequestDto {

  private int roomNumber;
  private String floor;
  private String description;
  private String note;
  private List<String> guestRequirement;
}
