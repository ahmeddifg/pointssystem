package com.gt.adloyaltypointsservice.messaging.listeners;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.gt.adloyaltypointsservice.application.commands.transactions.EarnCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.EarnCommandDto;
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
          EarnCommandDto earnRequest = objectMapper.readValue(stringStringConsumerRecord.value(), EarnCommandDto.class);
          this.earnCommand.earnProcessRequest(earnRequest);
      } catch (Exception e) {
        }
    }
}
