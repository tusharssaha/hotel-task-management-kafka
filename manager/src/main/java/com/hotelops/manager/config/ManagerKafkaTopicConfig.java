package com.hotelops.manager.config;

import static com.hotelops.manager.util.Constants.HOUSEKEEPING_TOPIC;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class ManagerKafkaTopicConfig {

  @Bean
  public NewTopic kafkaHouseKeepingTopic() {
    return TopicBuilder.name(HOUSEKEEPING_TOPIC).partitions(3).build();
  }
}
