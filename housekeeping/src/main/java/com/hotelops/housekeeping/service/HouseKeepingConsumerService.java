package com.hotelops.housekeeping.service;

import static com.hotelops.housekeeping.util.Constants.HOUSEKEEPING_TOPIC;
import static com.hotelops.housekeeping.util.Constants.HOUSEKEEPING_TOPIC_SECURITY;

import com.hotelops.housekeeping.dto.RoomServiceRequestDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;

@Service
@Slf4j
public class HouseKeepingConsumerService {

  @KafkaListener(topics = HOUSEKEEPING_TOPIC, properties = {
      "spring.json.value.default.type=com.hotelops.housekeeping.dto.RoomServiceRequestDto"})
  public void houseKeepingConsumer(RoomServiceRequestDto serviceRequestDto) {
    log.info("room no: {}, description :{}", serviceRequestDto.getRoomNumber(), serviceRequestDto.getDescription()
    );
  }

  @KafkaListener(topics = HOUSEKEEPING_TOPIC_SECURITY, properties = {
      "spring.json.value.default.type=com.hotelops.housekeeping.dto.RoomServiceRequestDto"})
  public void houseKeepingConsumerSecurity(
      @Payload RoomServiceRequestDto serviceRequestDto,
      @Header("auth-token") String token) {

    if (!"secret123".equals(token)) {
      log.error("Unauthorized message");
      return;
    }

    log.info("room no: {}, description: {}",
        serviceRequestDto.getRoomNumber(),
        serviceRequestDto.getDescription());
  }
}

