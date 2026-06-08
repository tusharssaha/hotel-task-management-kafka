package com.hotelops.manager.service;

import static com.hotelops.manager.util.Constants.HOUSEKEEPING_TOPIC;
import static com.hotelops.manager.util.Constants.HOUSEKEEPING_TOPIC_SECURITY;

import com.hotelops.manager.dto.HousekeepingKafkaRequestDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

@Service
@Slf4j
public class HouseKeepingProducerService {

  private KafkaTemplate<String, HousekeepingKafkaRequestDto> kafkaTemplate;

  public HouseKeepingProducerService(KafkaTemplate<String, HousekeepingKafkaRequestDto> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendMessage(HousekeepingKafkaRequestDto housekeepingRequestDto) {
    log.info("Producer Msg for topic: {}, housekeepingRequestDto: {}", HOUSEKEEPING_TOPIC, housekeepingRequestDto);

    kafkaTemplate.send(HOUSEKEEPING_TOPIC, housekeepingRequestDto)
        .whenComplete((result, ex) -> {
          if (ex == null && result != null) {
            var metadata = result.getRecordMetadata();
            log.info("Message sent successfully -> Topic: {}, Partition: {}, Offset: {}",
                metadata.topic(),
                metadata.partition(),
                metadata.offset());
          } else {
            log.error("Failed to send message", ex);
          }
        });
  }

  public void sendMessageSecurity(HousekeepingKafkaRequestDto housekeepingRequestDto) {

    try {
      Message<HousekeepingKafkaRequestDto> message = MessageBuilder
          .withPayload(housekeepingRequestDto)
          .setHeader(KafkaHeaders.TOPIC, HOUSEKEEPING_TOPIC_SECURITY)
          .setHeader("auth-token", "secret123")
          .build();

      kafkaTemplate.send(message);
    } catch (Exception e){
      log.error("failed in security method, reason: {}", e.getMessage());
    }
  }
}

