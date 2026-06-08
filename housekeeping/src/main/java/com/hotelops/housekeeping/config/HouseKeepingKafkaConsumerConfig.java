//package com.hotelops.housekeeping.config;
//
//import com.hotelops.housekeeping.dto.RoomServiceRequestDto;
//import java.util.Map;
//import org.apache.kafka.clients.consumer.ConsumerConfig;
//import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.kafka.annotation.EnableKafka;
//import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
//import org.springframework.kafka.core.ConsumerFactory;
//import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
//import org.springframework.kafka.support.serializer.JsonDeserializer;
//
///**
// * In our architecture, producer and consumer use different DTO classes with identical fields. Since
// * the classes belong to different packages, relying on type headers can cause deserialization
// * issues because the consumer cannot resolve the producer’s class reference.
// * <p>
// * To avoid this, we configure the Kafka consumer to ignore type headers and deserialize messages
// * based on the method parameter type. As long as the JSON structure matches the consumer DTO
// * fields, deserialization works correctly without requiring the same DTO class.
// */
//@Configuration
//@EnableKafka
//public class HouseKeepingKafkaConsumerConfig {
//
//  private final KafkaProperties kafkaProperties;
//
//  public HouseKeepingKafkaConsumerConfig(KafkaProperties kafkaProperties) {
//    this.kafkaProperties = kafkaProperties;
//  }
//
//  /**
//   * This uses Spring Boot's auto-configured ConsumerFactory. No manual JsonDeserializer creation
//   * required.
//   */
//  /**
//   * This Bean creates the Kafka Listener Container Factory.
//   * <p>
//   * What it does: -------------- - Creates listener containers for @KafkaListener methods - Manages
//   * Kafka consumer threads - Polls messages from Kafka broker - Converts messages using configured
//   * deserializer - Delivers converted object to your listener method - Manages offset commits
//   * <p>
//   * If the bean name is 'kafkaListenerContainerFactory', Spring will use it automatically for all
//   * @KafkaListener methods.
//   * <p>
//   * If you rename it, you must reference it explicitly in @KafkaListener.
//   * Ex: if we rename it to 'customKafkaListenerFactory'
//   * @KafkaListener(
//   *     topics = "room-topic",
//   *     containerFactory = "customKafkaListenerFactory"
//   * )
//   */
////  @Bean
////  public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory(
////      ConsumerFactory<String, Object> consumerFactory) {
////
////    ConcurrentKafkaListenerContainerFactory<String, Object> factory =
////        new ConcurrentKafkaListenerContainerFactory<>();
////
////    factory.setConsumerFactory(consumerFactory);
////
////    return factory;
////  }
//
//
//  @Bean
//  public ConsumerFactory<String, RoomServiceRequestDto> orderConsumerFactory() {
//
//    Map<String, Object> props = kafkaProperties.buildConsumerProperties();
//
//    props.put(ConsumerConfig.GROUP_ID_CONFIG, "order-group");
//    props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, RoomServiceRequestDto.class.getName());
//
//    return new DefaultKafkaConsumerFactory<>(props);
//  }
//
//  @Bean
//  public ConcurrentKafkaListenerContainerFactory<String, RoomServiceRequestDto>
//  roomServiceKafkaListenerContainerFactory(ConsumerFactory<String, RoomServiceRequestDto> consumerFactory) {
//
//    ConcurrentKafkaListenerContainerFactory<String, RoomServiceRequestDto> factory =
//        new ConcurrentKafkaListenerContainerFactory<>();
//
//    factory.setConsumerFactory(consumerFactory);
//
//    return factory;
//  }
//}
