package com.gt.adloyaltypointsservice.messaging.listeners;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.gt.adloyaltypointsservice.application.commands.product.EarnCommand;
import com.gt.adloyaltypointsservice.channels.product.request.EarnRequest;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EarnEventListener {

    private final ObjectMapper objectMapper;
    EarnCommand earnCommand;

    public EarnEventListener(ObjectMapper objectMapper,EarnCommand earnCommand) {
        this.objectMapper = objectMapper;
        this.earnCommand=earnCommand;
    }

    @KafkaListener(topics = "${loyalty.kafka.topics.earn}", groupId = "${spring.kafka.consumer.group-id}")
    public void onEarnEvent(ConsumerRecord<String, String> stringStringConsumerRecord) {
      try {
          EarnRequest earnRequest = objectMapper.readValue(stringStringConsumerRecord.value(), EarnRequest.class);
          this.earnCommand.earnProcessRequest(earnRequest);
      } catch (Exception e) {
        }
    }
}
