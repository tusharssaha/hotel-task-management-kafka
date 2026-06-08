package com.hotelops.manager.controller;

import com.hotelops.manager.dto.HousekeepingKafkaRequestDto;
import com.hotelops.manager.service.HouseKeepingProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/v1/manager")
public class HouseKeepingController {

  private HouseKeepingProducerService houseKeepingProducerService;

  public HouseKeepingController(HouseKeepingProducerService houseKeepingProducerService) {
    this.houseKeepingProducerService = houseKeepingProducerService;
  }

  @PostMapping("/house-keeping")
  public ResponseEntity<String> houseKeepingProducer(@RequestBody HousekeepingKafkaRequestDto housekeepingRequestDto){
    log.info("House-keeping kafka producer");
//    houseKeepingProducerService.sendMessage(housekeepingRequestDto);
    houseKeepingProducerService.sendMessageSecurity(housekeepingRequestDto);
    return ResponseEntity.ok("Successfully send msg to House-Keeping");
  }
}
